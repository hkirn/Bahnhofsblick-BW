package io.github.hkirn.bahnhofsblick.data;

import java.util.Map;

/**
 * Turns coded values of the NVBW dataset (e.g. "VorderradhalterOhneBuegelzusatz",
 * "keine_Beleuchtung") into readable German text for display. Values that are not known are shown
 * as they are; only underscores between words are replaced by spaces.
 */
public final class ValueLabels {

  /** Known coded values, collected from the NVBW CSV files (December 2026). */
  private static final Map<String, String> LABELS = Map.ofEntries(
      // Fahrradanlage: Anlagentyp
      Map.entry("Anlehnbuegel", "Anlehnbügel"),
      Map.entry("VorderradhalterMitBuegelzusatz", "Vorderradhalter mit Bügelzusatz"),
      Map.entry("VorderradhalterOhneBuegelzusatz", "Vorderradhalter ohne Bügelzusatz"),
      Map.entry("doppelstoeckig", "doppelstöckig"),
      Map.entry("automatischesParksystem", "automatisches Parksystem"),
      // Haltesteig: Beleuchtung_am_Steig
      Map.entry("Strassenbeleuchtung", "Straßenbeleuchtung"),
      // Parkplatz: Nutzungsbedingungen
      Map.entry("mitbParkschein", "mit Parkschein"),
      Map.entry("keineAngaben", "keine Angaben"),
      // Stationsplan: Bodenindikatorart
      Map.entry("Hinweisfeld_vor_Plan", "Hinweisfeld vor dem Plan"),
      // all objects: Koordinatenqualität
      Map.entry("validierte-Position", "validierte Position"));

  private ValueLabels() {
  }

  /** Returns the readable form of a value from the dataset; null stays null. */
  public static String readable(String value) {
    if (value == null) {
      return null;
    }
    String trimmed = value.trim();
    String label = LABELS.get(trimmed);
    if (label != null) {
      return label;
    }
    // e.g. "Vitrine_mit_Licht"; leaves e-mail addresses, URLs and free text alone
    if (trimmed.matches("\\p{L}+(_\\p{L}+)+")) {
      return trimmed.replace('_', ' ');
    }
    return value;
  }
}
