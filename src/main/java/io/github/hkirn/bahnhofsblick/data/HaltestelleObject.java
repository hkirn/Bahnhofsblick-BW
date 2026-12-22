package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class HaltestelleObject extends ObjectTemplate {
  private String district;
  private String town;
  private String ortsteil;
  private boolean Sitzplaetze;
  private boolean Unterstand;
  private boolean RollstuhlflaecheImUnterstand;
  private boolean Fahrplananzeigetafel;
  private boolean Fahrplananzeigetafel_akustisch;
  private boolean Ansagen_vorhanden;
  private boolean Defibrillator;
  private String Defibrilator_Lagebeschreibung;
  private boolean Gepaeckaufbewahrung;
  private boolean Gepaecktransport;
  private boolean InduktiveHoeranlage;
  private String InduktiveHoeranlageStandort;
  private String InfoNotrufsaeule;
  private boolean Bahnhofsmission;
  private String HaltestelleTotale_Foto;
  private String SitzeOderUnterstand_Foto;
  private String SitzeOderUnterstandUmgebung_Foto;
  private String Fahrplananzeigetafel_Foto;
  private String Defibrillator_Foto;
  private String Gepaeckaufbewahrung_Foto;
  private String InfoNotrufsaeule_Foto;
  private String Bahnhofsmision_Foto;
  private String BahnhofsmissionWeg_Foto;
  private String BahnhofsmissionOeffunungszeiten_Foto;
  private String WeitereBilder1_Foto;
  private String WeitereBilder2_Foto;
  private String WeitereBilder3_Foto;

  public HaltestelleObject(CsvRow row) {
    //System.out.println(this + "angelegt");
    setCommonVariables(row);
    setVariables(row);
  }

  private void setVariables(CsvRow row) {
    this.Sitzplaetze = convertToBool(row.get("Sitzplätze"));
    this.Unterstand = convertToBool(row.get("Unterstand"));
    this.RollstuhlflaecheImUnterstand = convertToBool(row.get("RollstuhlflächeImUnterstand"));
    this.Fahrplananzeigetafel = convertToBool(row.get("Fahrplananzeigetafel"));
    this.Fahrplananzeigetafel_akustisch = convertToBool(row.get("Fahrplananzeigetafel_akustisch"));
    this.Ansagen_vorhanden = convertToBool(row.get("Ansagen_vorhanden"));
    this.Defibrillator = convertToBool(row.get("Defibrillator"));
    this.Defibrilator_Lagebeschreibung = convertToNull(row.get("Defibrillator_Lagebeschreibung"));
    this.Gepaeckaufbewahrung = convertToBool(row.get("Gepäckaufbewahrung"));
    this.Gepaecktransport = convertToBool(row.get("Gepäcktransport"));
    this.InduktiveHoeranlage = convertToBool(row.get("InduktiveHöranlage"));
    this.InduktiveHoeranlageStandort = convertToNull(row.get("InduktiveHöranlageStandort"));
    this.InfoNotrufsaeule = convertToNull(row.get("InfoNotrufsäule"));
    this.Bahnhofsmission = convertToBool(row.get("Bahnhofsmission"));
    this.HaltestelleTotale_Foto = convertToNull(row.get("HaltestelleTotale_Foto"));
    this.SitzeOderUnterstand_Foto = convertToNull(row.get("SitzeOderUnterstand_Foto"));
    this.SitzeOderUnterstandUmgebung_Foto = convertToNull(row.get("SitzeOderUnterstandUmgebung_Foto"));
    this.Fahrplananzeigetafel_Foto = convertToNull(row.get("Fahrplananzeigetafel_Foto"));
    this.Defibrillator_Foto = convertToNull(row.get("Defibrillator_Foto"));
    this.Gepaeckaufbewahrung_Foto = convertToNull(row.get("Gepäckaufbewahrung_Foto"));
    this.InfoNotrufsaeule_Foto = convertToNull(row.get("InfoNotrufsäule_Foto"));
    this.Bahnhofsmision_Foto = convertToNull(row.get("Bahnhofsmission_Foto"));
    this.BahnhofsmissionWeg_Foto = convertToNull(row.get("BahnhofsmissionWeg_Foto"));
    this.BahnhofsmissionOeffunungszeiten_Foto = convertToNull(row.get("BahnhofsmissionÖffnungszeiten_Foto"));
    this.WeitereBilder1_Foto = convertToNull(row.get("WeitereBilder1_Foto"));
    this.WeitereBilder2_Foto = convertToNull(row.get("WeitereBilder2_Foto"));
    this.WeitereBilder3_Foto = convertToNull(row.get("WeitereBilder3_Foto"));
    this.fotoToShow = this.HaltestelleTotale_Foto;
    // town from the dataset (since 2025), district from the official key in the id
    this.town = convertToNull(row.get("Gemeinde"));
    this.ortsteil = convertToNull(row.get("Ortsteil"));
    this.district = Landkreise.fromId(getID());
  }

  public String getDistrict() {
    return district;
  }

  public String getTown() {
    return town;
  }

  /** Part of the town, often the railway's spelling, e.g. "Höfingen (Württ)" in Leonberg. */
  public String getOrtsteil() {
    return ortsteil;
  }

  public String getFotoStatus(){
    if (this.HaltestelleTotale_Foto == null){
      return "Nein";
    }
    else {
      return "Ja";
    }
  }

  public boolean hasAnsagen() {
    return Ansagen_vorhanden;
  }

  public boolean hasAkustischeAnzeige() {
    return Fahrplananzeigetafel_akustisch;
  }

  public boolean hasInduktiveHoeranlage() {
    return InduktiveHoeranlage;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Landkreis", this.district));
    info.add(new InfoObject("Gemeinde", this.town));
    if (this.ortsteil != null && !this.ortsteil.equals(this.town)) {
      info.add(new InfoObject("Ortsteil", this.ortsteil));
    }
    info.add(new InfoObject("Sitzplätze", boolToString(Sitzplaetze)));
    info.add(new InfoObject("Unterstand", boolToString(Unterstand)));
    info.add(
        new InfoObject("Rollstuhlfläche Unterstand", boolToString(RollstuhlflaecheImUnterstand)));
    info.add(new InfoObject("Fahrplananzeigetafel", boolToString(Fahrplananzeigetafel)));
    info.add(
        new InfoObject(
            "Fahrplananzeigetafel akustisch", boolToString(Fahrplananzeigetafel_akustisch)));
    info.add(new InfoObject("Ansagen vorhanden", boolToString(Ansagen_vorhanden)));
    info.add(new InfoObject("Defibrillator vorhanden", boolToString(Defibrillator)));
    info.add(new InfoObject("Defibrillator Lagebeschreibung", Defibrilator_Lagebeschreibung));
    info.add(new InfoObject("Gepäckaufbewahrung", boolToString(Gepaeckaufbewahrung)));
    info.add(new InfoObject("Gepäcktransport", boolToString(Gepaecktransport)));
    info.add(new InfoObject("induktive Höranlage", boolToString(InduktiveHoeranlage)));
    info.add(new InfoObject("Standort induktive Höranlage", InduktiveHoeranlageStandort));
    info.add(new InfoObject("Info-/Notrufsäule", InfoNotrufsaeule));
    info.add(new InfoObject("Bahnhofsmission", boolToString(Bahnhofsmission)));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Haltestelle Foto", HaltestelleTotale_Foto));
    link.add(new LinkObject("Sitze/Unterstand Foto", SitzeOderUnterstand_Foto));
    link.add(new LinkObject("Umgebung Sitze/Unterstand", SitzeOderUnterstandUmgebung_Foto));
    link.add(new LinkObject("Fahrplananzeigetafel", Fahrplananzeigetafel_Foto));
    link.add(new LinkObject("Defibrillator Foto", Defibrillator_Foto));
    link.add(new LinkObject("Gepäckaufbewahrung Foto", Gepaeckaufbewahrung_Foto));
    link.add(new LinkObject("Foto Info-/Notrufsäule", InfoNotrufsaeule_Foto));
    link.add(new LinkObject("Bahnhofsmission Foto", Bahnhofsmision_Foto));
    link.add(new LinkObject("Weg zu Bahnhofsmission Foto", BahnhofsmissionWeg_Foto));
    link.add(
        new LinkObject(
            "Bahnhofsmission Öffnungszeiten Foto", BahnhofsmissionOeffunungszeiten_Foto));
    link.add(new LinkObject("Weiteres Foto 1", WeitereBilder1_Foto));
    link.add(new LinkObject("Weiteres Foto 2", WeitereBilder2_Foto));
    link.add(new LinkObject("Weiteres Foto 3", WeitereBilder3_Foto));
    link.add(new LinkObject("Haltestellenposition OpenStreetMap", getPosLink(getPos())));
    return link;
  }
}
