package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class NvbwDatasetTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  private static final String ZIP = "https://example.org/all.zip";
  private static final String BASE = "https://example.org/csv/";
  private static final long DATE = 1_789_000_000_000L;

  @TempDir
  public Path dir;

  private static byte[] bytes(String text) {
    return text.getBytes(StandardCharsets.UTF_8);
  }

  private static byte[] zip(String... nameAndContent) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    try (ZipOutputStream zip = new ZipOutputStream(out)) {
      for (int i = 0; i < nameAndContent.length; i += 2) {
        zip.putNextEntry(new ZipEntry(nameAndContent[i]));
        zip.write(bytes(nameAndContent[i + 1]));
        zip.closeEntry();
      }
    }
    return out.toByteArray();
  }

  /** Fake server: ZIP and single files by URL; records the requested URLs. */
  private static class FakeServer implements DatasetCache.Fetcher {
    byte[] zip;
    final List<String> requests = new ArrayList<>();

    @Override
    public DatasetCache.Response fetch(String url, long since) throws IOException {
      requests.add(url);
      if (url.equals(ZIP)) {
        if (zip == null) {
          throw new ConnectException("no zip");
        }
        return new DatasetCache.Response(200, zip, DATE);
      }
      return new DatasetCache.Response(200, bytes("single " + url.substring(BASE.length())), DATE);
    }
  }

  @Test
  public void filesComeFromTheZipLoadedOnce() throws IOException {
    FakeServer server = new FakeServer();
    server.zip = zip("BFRK_Aufzug.csv", "aufzug", "data/BFRK_Weg.csv", "weg");
    NvbwDataset dataset = new NvbwDataset(new DatasetCache(dir, server), ZIP, BASE);

    assertArrayEquals(bytes("aufzug"), dataset.read("BFRK_Aufzug.csv").content());
    DatasetCache.Result weg = dataset.read("BFRK_Weg.csv"); // folder in the ZIP is ignored
    assertArrayEquals(bytes("weg"), weg.content());
    assertEquals(DATE, weg.lastModified());
    assertEquals(List.of(ZIP), server.requests);
  }

  @Test
  public void missingFileInZipIsLoadedOnItsOwn() throws IOException {
    FakeServer server = new FakeServer();
    server.zip = zip("BFRK_Aufzug.csv", "aufzug");
    NvbwDataset dataset = new NvbwDataset(new DatasetCache(dir, server), ZIP, BASE);

    assertArrayEquals(bytes("single BFRK_Treppe.csv"), dataset.read("BFRK_Treppe.csv").content());
    assertEquals(List.of(ZIP, BASE + "BFRK_Treppe.csv"), server.requests);
  }

  @Test
  public void withoutZipTheSingleFilesAreUsed() throws IOException {
    FakeServer server = new FakeServer(); // zip == null: download fails
    NvbwDataset dataset = new NvbwDataset(new DatasetCache(dir, server), ZIP, BASE);

    assertArrayEquals(bytes("single BFRK_Aufzug.csv"), dataset.read("BFRK_Aufzug.csv").content());
    dataset.read("BFRK_Weg.csv");
    // the ZIP is tried only once
    assertEquals(List.of(ZIP, BASE + "BFRK_Aufzug.csv", BASE + "BFRK_Weg.csv"), server.requests);
  }

  @Test
  public void brokenZipFallsBackToSingleFiles() throws IOException {
    FakeServer server = new FakeServer();
    server.zip = bytes("this is not a zip file");
    NvbwDataset dataset = new NvbwDataset(new DatasetCache(dir, server), ZIP, BASE);

    assertArrayEquals(bytes("single BFRK_Aufzug.csv"), dataset.read("BFRK_Aufzug.csv").content());
  }

  @Test
  public void offlineZipIsMarkedOffline() throws IOException {
    FakeServer server = new FakeServer();
    server.zip = zip("BFRK_Aufzug.csv", "aufzug");
    new NvbwDataset(new DatasetCache(dir, server), ZIP, BASE).read("BFRK_Aufzug.csv");
    server.zip = null; // now offline: the saved ZIP is used

    DatasetCache.Result result =
        new NvbwDataset(new DatasetCache(dir, server), ZIP, BASE).read("BFRK_Aufzug.csv");

    assertArrayEquals(bytes("aufzug"), result.content());
    assertTrue(result.offline());
  }
}
