package io.github.hkirn.bahnhofsblick.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
 * Short overview of a station ("Auf einen Blick"), built only from what the dataset contains. The
 * dataset has no field for step-free access to the platforms, so the overview does not claim one.
 */
public final class StationSummary {

  private StationSummary() {
  }

  /**
   * @param counts number of objects per type, keys as in StationManager.getObjekteList
   *     ("Aufzug", "Rampe", ...)
   */
  public static List<String> lines(
      HaltestelleObject station,
      List<HaltesteigObject> platforms,
      List<ToiletteObject> toilets,
      Map<String, Integer> counts) {
    return lines(Dataset.BAHNHOEFE, station, platforms, toilets, counts);
  }

  /** As above, with the words of the dataset ("Bahnsteige" or "Steige"). */
  public static List<String> lines(
      Dataset dataset,
      HaltestelleObject station,
      List<HaltesteigObject> platforms,
      List<ToiletteObject> toilets,
      Map<String, Integer> counts) {
    List<String> lines = new ArrayList<>();
    lines.add(platformLine(dataset, platforms));
    lines.add(levelChangeLine(counts));
    if (!toilets.isEmpty()) {
      boolean wheelchair = toilets.stream().anyMatch(ToiletteObject::isRollstuhltauglich);
      lines.add(toilets.size() == 1
          ? "Toilette: " + (wheelchair ? "rollstuhlgerecht" : "nicht rollstuhlgerecht")
          : "Toiletten: " + toilets.size() + (wheelchair ? ", davon rollstuhlgerecht" : ", keine rollstuhlgerecht"));
    }
    lines.add("Ansagen: " + yesNo(station.hasAnsagen())
        + "  ·  Anzeigetafel akustisch: " + yesNo(station.hasAkustischeAnzeige())
        + "  ·  Induktive Höranlage: " + yesNo(station.hasInduktiveHoeranlage()));
    return lines;
  }

  static String platformLine(List<HaltesteigObject> platforms) {
    return platformLine(Dataset.BAHNHOEFE, platforms);
  }

  static String platformLine(Dataset dataset, List<HaltesteigObject> platforms) {
    if (platforms.isEmpty()) {
      return dataset.platforms() + ": keine Angaben";
    }
    TreeSet<Integer> heights = new TreeSet<>();
    for (HaltesteigObject platform : platforms) {
      if (platform.getSteighoeheCm() > 0) {
        heights.add(platform.getSteighoeheCm());
      }
    }
    String line = platforms.size() == 1
        ? "1 " + dataset.platform() : platforms.size() + " " + dataset.platforms();
    if (!heights.isEmpty()) {
      line += ", Höhe " + joinGerman(heights.stream().map(String::valueOf).toList()) + " cm";
    }
    return line;
  }

  static String levelChangeLine(Map<String, Integer> counts) {
    List<String> parts = new ArrayList<>();
    addCount(parts, counts, "Aufzug", "Aufzug", "Aufzüge");
    addCount(parts, counts, "Rampe", "Rampe", "Rampen");
    addCount(parts, counts, "Rolltreppe", "Rolltreppe", "Rolltreppen");
    addCount(parts, counts, "Treppe", "Treppe", "Treppen");
    return "Höhe überwinden: "
        + (parts.isEmpty() ? "keine Aufzüge, Rampen oder Treppen erfasst" : String.join(", ", parts));
  }

  private static void addCount(
      List<String> parts, Map<String, Integer> counts, String type, String singular, String plural) {
    int count = counts.getOrDefault(type, 0);
    if (count > 0) {
      parts.add(count + " " + (count == 1 ? singular : plural));
    }
  }

  /** "55", "55 und 76", "38, 55 und 76". */
  static String joinGerman(List<String> items) {
    if (items.size() <= 1) {
      return String.join("", items);
    }
    return String.join(", ", items.subList(0, items.size() - 1)) + " und " + items.get(items.size() - 1);
  }

  private static String yesNo(boolean value) {
    return value ? "ja" : "nein";
  }
}
