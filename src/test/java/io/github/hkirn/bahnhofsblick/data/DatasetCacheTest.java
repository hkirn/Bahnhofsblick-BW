package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.net.ConnectException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class DatasetCacheTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  private static final String URL = "https://example.org/data/BFRK_Test.csv";
  private static final long DATE = 1_789_000_000_000L;

  @TempDir
  public Path dir;

  /** Fake server: answers with the queued responses and records If-Modified-Since. */
  private static class FakeServer implements DatasetCache.Fetcher {
    final List<Object> answers = new ArrayList<>();
    final List<Long> ifModifiedSince = new ArrayList<>();

    @Override
    public DatasetCache.Response fetch(String url, long since) throws IOException {
      ifModifiedSince.add(since);
      Object answer = answers.remove(0);
      if (answer instanceof IOException e) {
        throw e;
      }
      return (DatasetCache.Response) answer;
    }
  }

  private static byte[] bytes(String text) {
    return text.getBytes(StandardCharsets.UTF_8);
  }

  @Test
  public void downloadIsSavedAndReusedWhenNotModified() throws IOException {
    FakeServer server = new FakeServer();
    server.answers.add(new DatasetCache.Response(200, bytes("a;b\n1;2"), DATE));
    server.answers.add(new DatasetCache.Response(304, null, 0));
    DatasetCache cache = new DatasetCache(dir, server);

    DatasetCache.Result first = cache.load(URL);
    DatasetCache.Result second = cache.load(URL);

    assertEquals(List.of(0L, DATE), server.ifModifiedSince);
    assertArrayEquals(bytes("a;b\n1;2"), second.content());
    assertEquals(DATE, second.lastModified());
    assertFalse(first.offline());
    assertFalse(second.offline());
    assertTrue(Files.isRegularFile(dir.resolve("BFRK_Test.csv")));
  }

  @Test
  public void newerDataReplacesSavedCopy() throws IOException {
    FakeServer server = new FakeServer();
    server.answers.add(new DatasetCache.Response(200, bytes("old"), DATE));
    server.answers.add(new DatasetCache.Response(200, bytes("new"), DATE + 1000));
    server.answers.add(new DatasetCache.Response(304, null, 0));
    DatasetCache cache = new DatasetCache(dir, server);

    cache.load(URL);
    cache.load(URL);
    DatasetCache.Result result = cache.load(URL);

    assertArrayEquals(bytes("new"), result.content());
    assertEquals(DATE + 1000, result.lastModified());
  }

  @Test
  public void withoutNetworkTheSavedCopyIsUsed() throws IOException {
    FakeServer server = new FakeServer();
    server.answers.add(new DatasetCache.Response(200, bytes("saved"), DATE));
    server.answers.add(new ConnectException("no network"));
    server.answers.add(new DatasetCache.Response(500, null, 0));
    DatasetCache cache = new DatasetCache(dir, server);

    cache.load(URL);
    DatasetCache.Result offline = cache.load(URL);
    DatasetCache.Result serverError = cache.load(URL);

    assertArrayEquals(bytes("saved"), offline.content());
    assertTrue(offline.offline());
    assertEquals(DATE, offline.lastModified());
    assertTrue(serverError.offline());
  }

  @Test
  public void withoutNetworkAndCacheTheErrorIsReported() {
    FakeServer server = new FakeServer();
    server.answers.add(new ConnectException("no network"));
    DatasetCache cache = new DatasetCache(dir, server);
    assertThrows(IOException.class, () -> cache.load(URL));
  }

  @Test
  public void missingOrBrokenDateMeansUnconditionalDownload() throws IOException {
    Files.write(dir.resolve("BFRK_Test.csv"), bytes("saved"));
    Files.writeString(dir.resolve("BFRK_Test.csv.lastmodified"), "kaputt");
    FakeServer server = new FakeServer();
    server.answers.add(new DatasetCache.Response(200, bytes("fresh"), DATE));
    DatasetCache cache = new DatasetCache(dir, server);

    DatasetCache.Result result = cache.load(URL);

    assertEquals(List.of(0L), server.ifModifiedSince);
    assertArrayEquals(bytes("fresh"), result.content());
  }

  @Test
  public void unwritableCacheStillReturnsTheDownload() throws IOException {
    Path blocked = dir.resolve("file-instead-of-directory");
    Files.writeString(blocked, "x");
    FakeServer server = new FakeServer();
    server.answers.add(new DatasetCache.Response(200, bytes("data"), DATE));
    DatasetCache cache = new DatasetCache(blocked, server);

    assertArrayEquals(bytes("data"), cache.load(URL).content());
  }
}
