package io.github.hkirn.bahnhofsblick.data;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * The files of an NVBW dataset. They are read from the ZIP file that contains all CSV files of the
 * dataset (about 3 MB instead of about 11 MB for the single files, and all files of the same
 * date). If the ZIP file cannot be loaded or lacks a file, that file is loaded on its own.
 */
public class NvbwDataset {

  private final DatasetCache cache;
  private final String zipUrl;
  private final String csvBaseUrl;
  private Map<String, byte[]> zipEntries;
  private DatasetCache.Result zipResult;
  private boolean zipFailed;

  /**
   * @param zipUrl URL of the ZIP file with all CSV files
   * @param csvBaseUrl URL of the folder with the single CSV files (ending with "/")
   */
  public NvbwDataset(DatasetCache cache, String zipUrl, String csvBaseUrl) {
    this.cache = cache;
    this.zipUrl = zipUrl;
    this.csvBaseUrl = csvBaseUrl;
  }

  /**
   * Content of a CSV file of the dataset, e.g. "BFRK_Aufzug.csv", with its date and whether it
   * came from the local copy because the server could not be reached.
   *
   * @throws IOException if the file is neither in the ZIP file nor available on its own
   */
  public synchronized DatasetCache.Result read(String fileName) throws IOException {
    loadZip();
    if (zipEntries != null) {
      byte[] content = zipEntries.get(fileName);
      if (content != null) {
        return new DatasetCache.Result(content, zipResult.lastModified(), zipResult.offline());
      }
      System.out.println("Datei fehlt in " + zipUrl + ": " + fileName + " – wird einzeln geladen");
    }
    return cache.load(csvBaseUrl + fileName);
  }

  /** Loads the ZIP file once; on failure the single files are used. */
  private void loadZip() {
    if (zipEntries != null || zipFailed) {
      return;
    }
    try {
      DatasetCache.Result result = cache.load(zipUrl);
      zipEntries = unzip(result.content());
      zipResult = result;
    } catch (IOException e) {
      zipFailed = true;
      System.out.println("ZIP-Datei konnte nicht geladen werden: " + zipUrl + " (" + e + ")"
          + " – die Dateien werden einzeln geladen");
    }
  }

  /** CSV files of a ZIP file by file name (folders in the ZIP file are ignored). */
  static Map<String, byte[]> unzip(byte[] zip) throws IOException {
    Map<String, byte[]> entries = new HashMap<>();
    try (ZipInputStream in = new ZipInputStream(new ByteArrayInputStream(zip))) {
      ZipEntry entry;
      while ((entry = in.getNextEntry()) != null) {
        if (!entry.isDirectory()) {
          String name = entry.getName();
          name = name.substring(name.lastIndexOf('/') + 1);
          entries.put(name, in.readAllBytes());
        }
      }
    }
    if (entries.isEmpty()) {
      throw new IOException("keine Dateien in der ZIP-Datei");
    }
    return entries;
  }
}
