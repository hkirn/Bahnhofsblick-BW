package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class ParkplatzObject extends ObjectTemplate {
  private String art;
  private String eigentuemer;
  private String nutzungsbedingungen;
  private int anzahlStellplaetzeGes;
  private int anzahlStellplaetzeBeh;
  private double[] posBehindertenparkplaetze;
  private String fotoParkplatz;
  private String fotoBehindertenParkplatz;
  private String fotoOeffungszeiten;
  private String fotoNutzungsbedingungen;
  private String fotoWegzuHaltestelle;

  public ParkplatzObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.art = convertToNull(row.get("Art"));
    this.eigentuemer = convertToNull(row.get("Eigentuemer"));
    this.nutzungsbedingungen = convertToNull(row.get("Nutzungsbedingungen"));
    this.anzahlStellplaetzeGes = convertToInt(row.get("Stellplatzanzahl_insgesamt"));
    this.anzahlStellplaetzeBeh = convertToInt(row.get("Stellplatzanzahl_Behinderte"));
    this.posBehindertenparkplaetze =
        new double[] {convertToDouble(row.get("Behindertenparkplaetze_Latitude")), convertToDouble(row.get("Behindertenparkplaetze_Longitude"))};
    this.fotoParkplatz = convertToNull(row.get("Parkplatz_Foto"));
    this.fotoBehindertenParkplatz = convertToNull(row.get("LageBehindertenplaetze_Foto"));
    this.fotoOeffungszeiten = convertToNull(row.get("Oeffnungszeiten_Foto"));
    this.fotoNutzungsbedingungen = convertToNull(row.get("Nutzungsbedingungen_Foto"));
    this.fotoWegzuHaltestelle = convertToNull(row.get("ParkplatzWegZurHaltestelle_Foto"));
    this.fotoToShow = this.fotoParkplatz;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Art", this.art));
    info.add(new InfoObject("Eigentümer", this.eigentuemer));
    info.add(new InfoObject("Nutzungsbedingungen", this.nutzungsbedingungen));
    info.add(new InfoObject("Anzahl Stellplätze", "" + this.anzahlStellplaetzeGes));
    info.add(new InfoObject("Anzahl Behindertenparkplätze", "" + this.anzahlStellplaetzeBeh));
    info.add(
        new InfoObject(
            "Position Behindertenparkplätze", convertToPosString(this.posBehindertenparkplaetze)));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(
        new LinkObject(
            "Position Behindertenparkplätze", getPosLink(this.posBehindertenparkplaetze)));
    link.add(new LinkObject("Foto Parkplatz", this.fotoParkplatz));
    link.add(new LinkObject("Foto Behindertenparkplatz", this.fotoBehindertenParkplatz));
    link.add(new LinkObject("Foto Öffnungszeiten", this.fotoOeffungszeiten));
    link.add(new LinkObject("Foto Nutzungsbedingungen", this.fotoNutzungsbedingungen));
    link.add(new LinkObject("Weg zur Haltestelle", this.fotoWegzuHaltestelle));
    return link;
  }

  public String getDescription() {
    return art;
  }
}
