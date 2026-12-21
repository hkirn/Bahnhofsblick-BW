package io.github.hkirn.bahnhofsblick.data;

import java.math.BigDecimal;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Turns coded values of the NVBW dataset (e.g. "VorderradhalterOhneBuegelzusatz",
 * "keine_Beleuchtung") into readable German text for display. Values that are not known are shown
 * as they are; only underscores between words are replaced by spaces.
 */
public final class ValueLabels {

  /** Known coded values, collected from the NVBW CSV files (December 2026). */
  private static final Map<String, String> LABELS = Map.ofEntries(
      // booleans written with "" + value (e.g. Fahrradanlage: Überdacht)
      Map.entry("true", "Ja"),
      Map.entry("false", "Nein"),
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

  private static final Pattern DECIMAL = Pattern.compile("-?\\d+\\.\\d+");
  private static final Pattern ZERO = Pattern.compile("-?0+([.,]0+)?");

  private ValueLabels() {
  }

  /**
   * True if a value should not be shown: empty, or a number 0. The object classes turn missing
   * numbers into 0, so 0 cannot be told apart from "not recorded".
   */
  public static boolean isMissing(String value) {
    return value == null || value.isBlank() || ZERO.matcher(value.trim()).matches();
  }

  /** Value as shown in the app: readable text, numbers in German format ("2,5", "12"). */
  public static String display(String value) {
    return formatNumber(readable(value));
  }

  /** "2.50" becomes "2,5", "12.0" becomes "12"; anything else stays as it is. */
  static String formatNumber(String value) {
    if (value == null || !DECIMAL.matcher(value.trim()).matches()) {
      return value;
    }
    return new BigDecimal(value.trim()).stripTrailingZeros().toPlainString().replace('.', ',');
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
