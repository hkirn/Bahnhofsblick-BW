package io.github.hkirn.bahnhofsblick.data;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Keeps the downloaded NVBW CSV files on disk:
 * <ul>
 *   <li>after a download the file and its Last-Modified date are saved,</li>
 *   <li>later loads send that date (If-Modified-Since); if the server answers 304 "not modified",
 *       the saved file is used,</li>
 *   <li>without network the saved file is used as well ("offline").</li>
 * </ul>
 * Files are written to a temporary file first and then moved, so an interrupted download never
 * replaces a good copy. Without a usable cache directory everything is downloaded as before.
 */
public class DatasetCache {

  /** Answer of the server: status code, body (only for 200) and its Last-Modified date. */
  public record Response(int status, byte[] body, long lastModified) {
  }

  /** Loads a URL; ifModifiedSince is 0 when there is no saved copy. */
  @FunctionalInterface
  public interface Fetcher {
    Response fetch(String url, long ifModifiedSince) throws IOException;
  }

  /** Content of a dataset file and where it came from. */
  public record Result(byte[] content, long lastModified, boolean offline) {
  }

  private final Path directory;
  private final Fetcher fetcher;

  public DatasetCache(Path directory, Fetcher fetcher) {
    this.directory = directory;
    this.fetcher = fetcher;
  }

  /** Cache in the user's cache directory, downloads over HTTP. */
  public static DatasetCache createDefault() {
    return new DatasetCache(defaultDirectory(), DatasetCache::httpFetch);
  }

  /**
   * Per-user cache directory: ~/.cache/bahnhofsblick (Linux, or $XDG_CACHE_HOME),
   * %LOCALAPPDATA%\Bahnhofsblick\Cache (Windows), ~/Library/Caches/Bahnhofsblick (macOS). The
   * system property bahnhofsblick.cacheDir overrides it (test runs).
   */
  static Path defaultDirectory() {
    String override = System.getProperty("bahnhofsblick.cacheDir");
    if (override != null && !override.isBlank()) {
      return Path.of(override);
    }
    String home = System.getProperty("user.home");
    String os = System.getProperty("os.name", "").toLowerCase();
    if (os.contains("win")) {
      String localAppData = System.getenv("LOCALAPPDATA");
      Path base = localAppData != null ? Path.of(localAppData) : Path.of(home, "AppData", "Local");
      return base.resolve("Bahnhofsblick").resolve("Cache");
    }
    if (os.contains("mac")) {
      return Path.of(home, "Library", "Caches", "Bahnhofsblick");
    }
    String xdg = System.getenv("XDG_CACHE_HOME");
    Path base = xdg != null && !xdg.isBlank() ? Path.of(xdg) : Path.of(home, ".cache");
    return base.resolve("bahnhofsblick");
  }

  /**
   * Returns the dataset file: downloaded if it changed, otherwise the saved copy.
   *
   * @throws IOException if it can neither be downloaded nor read from the cache
   */
  public Result load(String url) throws IOException {
    Path file = cacheFile(url);
    Path dateFile = file.resolveSibling(file.getFileName() + ".lastmodified");
    boolean cached = Files.isRegularFile(file);
    long cachedDate = cached ? readDate(dateFile) : 0;

    Response response;
    try {
      response = fetcher.fetch(url, cachedDate);
    } catch (IOException e) {
      if (cached) {
        return new Result(Files.readAllBytes(file), cachedDate, true);
      }
      throw e;
    }
    if (response.status() == HttpURLConnection.HTTP_NOT_MODIFIED && cached) {
      return new Result(Files.readAllBytes(file), cachedDate, false);
    }
    if (response.status() == HttpURLConnection.HTTP_OK && response.body() != null) {
      save(file, dateFile, response);
      return new Result(response.body(), response.lastModified(), false);
    }
    // unexpected answer (e.g. 404 or 500): better the saved copy than nothing
    if (cached) {
      return new Result(Files.readAllBytes(file), cachedDate, true);
    }
    throw new IOException("HTTP " + response.status() + " for " + url);
  }

  private Path cacheFile(String url) {
    String name = url.substring(url.lastIndexOf('/') + 1).replaceAll("[^A-Za-z0-9._-]", "_");
    return directory.resolve(name.isEmpty() ? "dataset.csv" : name);
  }

  private static long readDate(Path dateFile) {
    try {
      return Long.parseLong(Files.readString(dateFile, StandardCharsets.US_ASCII).trim());
    } catch (IOException | NumberFormatException e) {
      return 0; // no date: download unconditionally
    }
  }

  private void save(Path file, Path dateFile, Response response) {
    Path temp = null;
    try {
      Files.createDirectories(directory);
      temp = Files.createTempFile(directory, file.getFileName().toString(), ".tmp");
      Files.write(temp, response.body());
      try {
        Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException e) {
        Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
      }
      if (response.lastModified() > 0) {
        Files.writeString(dateFile, Long.toString(response.lastModified()), StandardCharsets.US_ASCII);
      } else {
        Files.deleteIfExists(dateFile);
      }
    } catch (IOException e) {
      // cache not writable: the app still works, it just downloads again next time
      System.out.println("Datensatz konnte nicht gespeichert werden: " + file + " (" + e + ")");
    } finally {
      if (temp != null) {
        try {
          Files.deleteIfExists(temp);
        } catch (IOException e) {
          // ignore
        }
      }
    }
  }

  static Response httpFetch(String url, long ifModifiedSince) throws IOException {
    HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
    connection.setConnectTimeout(10_000);
    connection.setReadTimeout(30_000);
    if (ifModifiedSince > 0) {
      connection.setIfModifiedSince(ifModifiedSince);
    }
    try {
      int status = connection.getResponseCode();
      if (status != HttpURLConnection.HTTP_OK) {
        return new Response(status, null, 0);
      }
      try (InputStream in = connection.getInputStream()) {
        return new Response(status, in.readAllBytes(), connection.getLastModified());
      }
    } finally {
      connection.disconnect();
    }
  }
}
