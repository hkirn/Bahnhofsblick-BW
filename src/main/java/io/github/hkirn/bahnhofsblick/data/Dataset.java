package io.github.hkirn.bahnhofsblick.data;

import java.util.Set;

/**
 * The two NVBW datasets with the same file format: railway stations (SPNV) and bus and light rail
 * stops (ÖPNV). Each is one ZIP file; the single CSV files are the fallback.
 */
public enum Dataset {
  BAHNHOEFE("Bahnhöfe", "Bahnhof", "Bahnsteig", "Bahnsteige",
      "BFRK-Barrierefreiheit_an_BW_Bahnhoefen.zip", "SPNV/", Set.of()),
  HALTESTELLEN("Haltestellen (Bus, Stadtbahn)", "Haltestelle", "Steig", "Steige",
      "BFRK_Barrierefreiheit_an_BW-Haltestellen.zip", "OEPNV/",
      // not part of the ÖPNV dataset: no download attempt for them
      Set.of("BFRK_Gleisquerung.csv", "BFRK_Rolltreppe.csv", "BFRK_Tuer.csv",
          "BFRK_Bahnsteigelement.csv"));

  private static final String URL_NVBW =
      "https://www.nvbw.de/fileadmin/user_upload/service/open_data/haltestellen/";

  private final String label;
  private final String station;
  private final String platform;
  private final String platforms;
  private final String zipFile;
  private final String csvFolder;
  private final Set<String> missingFiles;

  Dataset(String label, String station, String platform, String platforms, String zipFile,
      String csvFolder, Set<String> missingFiles) {
    this.label = label;
    this.station = station;
    this.platform = platform;
    this.platforms = platforms;
    this.zipFile = zipFile;
    this.csvFolder = csvFolder;
    this.missingFiles = missingFiles;
  }

  /** Name for the switch, e.g. "Haltestellen (Bus, Stadtbahn)". */
  public String label() {
    return label;
  }

  /** One station of the dataset: "Bahnhof" or "Haltestelle". */
  public String station() {
    return station;
  }

  /** One platform: "Bahnsteig" or "Steig". */
  public String platform() {
    return platform;
  }

  /** Several platforms: "Bahnsteige" or "Steige". */
  public String platforms() {
    return platforms;
  }

  public String zipUrl() {
    return URL_NVBW + zipFile;
  }

  public String csvBaseUrl() {
    return URL_NVBW + csvFolder;
  }

  /** False for the files this dataset does not have, e.g. escalators for bus stops. */
  public boolean hasFile(String fileName) {
    return !missingFiles.contains(fileName);
  }

  /** The dataset with the given name(); stations if the name is unknown. */
  public static Dataset fromName(String name) {
    for (Dataset dataset : values()) {
      if (dataset.name().equals(name)) {
        return dataset;
      }
    }
    return BAHNHOEFE;
  }
}
