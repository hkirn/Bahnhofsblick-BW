package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import java.util.Map;

/**
 * An element along a platform edge (BFRK_Bahnsteigelement.csv): start and end of the platform,
 * stop signs ("H-Tafel"), section signs, stair landings, roof and changes of the platform height,
 * numbered from the start of the platform. Shown with its platform (HaltesteigObject), not as an
 * object of its own.
 */
public class BahnsteigelementObject extends ObjectTemplate {

  private static final Map<String, String> ELEMENT_TYPES = Map.ofEntries(
      Map.entry("bahnsteig_beginn", "Bahnsteiganfang"),
      Map.entry("bahnsteig_ende", "Bahnsteigende"),
      Map.entry("haltepunkttafel", "Haltepunkttafel (H-Tafel)"),
      Map.entry("abschnittsbereichtafel", "Abschnittstafel"),
      Map.entry("orientierungszeichen", "Orientierungszeichen"),
      Map.entry("treppenzugang", "Treppenzugang"),
      Map.entry("ueberdachung_beginn", "Überdachung beginnt"),
      Map.entry("ueberdachung_ende", "Überdachung endet"),
      Map.entry("bahnsteighoehenaenderung", "Bahnsteighöhe ändert sich"),
      Map.entry("bahnsteighoehenaenderung_beginn", "Bahnsteighöhe ändert sich (Beginn)"),
      Map.entry("bahnsteighoehenaenderung_ende", "Bahnsteighöhe ändert sich (Ende)"));

  private String steigId;
  private int nummer;
  private String elementart;
  private String entfernung;
  private String foto;

  public BahnsteigelementObject(CsvRow row) {
    setCommonVariables(row);
    this.steigId = convertToNull(row.get("STEIG_ID"));
    this.nummer = convertToInt(row.get("Nummer"));
    this.elementart = convertToNull(row.get("Elementart"));
    this.entfernung = convertToNull(row.get("Entfernung_m"));
    this.foto = convertToNull(row.get("Element_Foto"));
    this.fotoToShow = this.foto;
  }

  /** Readable element type, e.g. "Treppenzugang"; the raw value if it is unknown. */
  public String getElementart() {
    if (elementart == null) {
      return null;
    }
    return ELEMENT_TYPES.getOrDefault(elementart, elementart);
  }

  /** Id of the platform (Haltesteig) the element belongs to; null if the dataset names none. */
  public String getSteigId() {
    return steigId;
  }

  public int getNummer() {
    return nummer;
  }

  /** Distance from the start of the platform in German format, e.g. "227,7 m"; null if unknown. */
  public String getEntfernungText() {
    if (entfernung == null) {
      return null;
    }
    return ValueLabels.formatNumber(entfernung) + " m";
  }

  /** E.g. "Treppenzugang (227,7 m)". */
  public String getDescription() {
    String text = elementart == null ? "unbekannt" : getElementart();
    String distance = getEntfernungText();
    return distance == null ? text : text + " (" + distance + ")";
  }

  /** Row for the platform's info table: "Am Bahnsteig, Nr. 4" = "Treppenzugang (227,7 m)". */
  public InfoObject getPlatformInfo() {
    return new InfoObject("Am Bahnsteig, Nr. " + nummer, getDescription());
  }

  /** Photo link for the platform: "Foto Nr. 2: Haltepunkttafel (H-Tafel)"; null without photo. */
  public LinkObject getPlatformPhoto() {
    if (foto == null) {
      return null;
    }
    String type = elementart == null ? "Element" : getElementart();
    return new LinkObject("Foto Nr. " + nummer + ": " + type, foto);
  }
}
