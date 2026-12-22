package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Objects;

public class HaltesteigObject extends ObjectTemplate {
  private String steig_Name;
  private String bodenbelag;
  private String steigtyp;
  private String hochboardart;
  private double steiglaenge_m;
  private int steigbreite_cm;
  private int steigbreiteEngstelle_cm;
  private int steighoehe_cm;
  private double laengsneigung;
  private double querneigung;
  private boolean bodenindEinstiegsbereich;
  private boolean bodenindLeitstreifen;
  private boolean bodenindAuffindstreifen;
  private String beleuchtungAmSteig;
  private boolean sitzplaetze;
  private boolean unterstand;
  private String rollstuhlflaecheImUnterstand;
  private boolean unterstandWaendeBodennah;
  private boolean unterstandKontrastelemente;
  private int sitzplaetzeSumme;
  private boolean abfallbehaelter;
  private boolean uhr;
  private boolean fahrzielanzeiger;
  private boolean fahrzielanzeigerAkustisch;
  private boolean fahrkartenautomat;
  private String fahrkartenautomatId;
  private double[] posFahrkartenautomat;
  private String fahrgastinfoart;
  private String fahrgastinfoKorrekteHoehe;
  private String fahrgastinfoBarrierefrei;
  private boolean ansagenVorhanden;
  private String infoNotrufSaeule;
  private boolean mobileRampe;
  private int mobileRampeLaengeCm;
  private int mobileRampeTragfaehigkeitKg;
  private boolean hublift;
  private int hubliftStellflaecheCm;
  private int hubliftTragfaehigkeitKg;
  private String fotoSteig;
  private String fotoSteig2;
  private String fotoSonstigerSteigtyp;
  private String fotoSteigGegenueber;
  private String fotoHochboardartSonstiges;
  private String fotoSteigbreite;
  private String fotoSteigbreiteEngstelle;
  private String fotoBodenindikatorenEinstiegsbereich;
  private String fotoBodenindikatorenLeitstreifen;
  private String fotoBodenindikatorenAuffindestreifen;
  private String fotoUnterstand;
  private String fotoUhr;
  private String fotoFahrkartenautomat;
  private String fotoFahrzielanzeiger;
  private String fotoUhrSteig;
  private String fotoHaltesteigmast;
  private String fotoFahrgastinfoNichtBarrierefrei;
  private String fotoInfoNotrufsaeule;
  private String fotoMobileRampeLage;
  private String fotoHubliftLage;
  private String fotoZuwegungVon;
  private String fotoZuwegungNach;
  private final String[] fotoZuwegungNr = new String[10];
  private final String[] fotoWeitere = new String[3];

  public HaltesteigObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    fixIdIfWrong();
  }

  private void setVariables(CsvRow row) {
    this.steig_Name = convertToNull(row.get("STEIG_Name"));
    this.bodenbelag = convertToNull(row.get("Bodenbelag"));
    this.steigtyp = convertToNull(row.get("Steigtyp"));
    this.hochboardart = convertToNull(row.get("Hochbordart"));
    this.steiglaenge_m = convertToDouble(row.get("Steiglaenge_m"));
    this.steigbreite_cm = convertToInt(row.get("Steigbreite_cm"));
    this.steigbreiteEngstelle_cm = convertToInt(row.get("Steigbreite_Engstelle_cm"));
    this.steighoehe_cm = convertToInt(row.get("Steighoehe_cm"));
    this.laengsneigung = convertToDouble(row.get("Laengsneigung"));
    this.querneigung = convertToDouble(row.get("Querneigung"));
    this.bodenindEinstiegsbereich = convertToBool(row.get("Bodind_Einstiegsbereich"));
    this.bodenindLeitstreifen = convertToBool(row.get("Bodind_Leitstreifen"));
    this.bodenindAuffindstreifen = convertToBool(row.get("Bodind_Auffindestreifen"));
    this.beleuchtungAmSteig = convertToNull(row.get("Beleuchtung_am_Steig"));
    this.sitzplaetze = convertToBool(row.get("Sitzplätze"));
    this.unterstand = convertToBool(row.get("Unterstand"));
    this.rollstuhlflaecheImUnterstand = convertToNull(row.get("RollstuhlflächeImUnterstand"));
    this.unterstandWaendeBodennah = convertToBool(row.get("Unterstand_WaendeBodennah"));
    this.unterstandKontrastelemente = convertToBool(row.get("Unterstand_Kontrastelemente"));
    this.sitzplaetzeSumme = convertToInt(row.get("SitzplatzSumme"));
    this.abfallbehaelter = convertToBool(row.get("Abfallbehaelter"));
    this.uhr = convertToBool(row.get("Uhr"));
    this.fahrzielanzeiger = convertToBool(row.get("Fahrtzielanzeiger"));
    this.fahrzielanzeigerAkustisch = convertToBool(row.get("Fahrtzielanzeiger_akustisch"));
    this.fahrkartenautomat = convertToBool(row.get("Fahrkartenautomat"));
    this.fahrkartenautomatId = convertToNull(row.get("Fahrkartenautomat_ID"));
    this.posFahrkartenautomat =
        new double[] {
          convertToDouble(row.get("Fahrkartenautomat_Lat")),
          convertToDouble(row.get("Fahrkartenautomat_Lon"))
        };
    this.fahrgastinfoart = convertToNull(row.get("Fahrgastinfoart"));
    this.fahrgastinfoKorrekteHoehe = convertToNull(row.get("Fahrgastinfo_korrektehoehe"));
    this.fahrgastinfoBarrierefrei = convertToNull(row.get("Fahrgastinfo_barrierefrei"));
    this.ansagenVorhanden = convertToBool(row.get("Ansagen_vorhanden"));
    this.infoNotrufSaeule = convertToNull(row.get("InfoNotrufsäule"));
    this.mobileRampe = convertToBool(row.get("MobileRampe"));
    this.mobileRampeLaengeCm = convertToInt(row.get("MobileRampe_Länge_cm"));
    this.mobileRampeTragfaehigkeitKg = convertToInt(row.get("MobileRampe_Tragfähigkeit_kg"));
    this.hublift = convertToBool(row.get("Hublift"));
    this.hubliftStellflaecheCm = convertToInt(row.get("Hublift_Stellfläche_cm"));
    this.hubliftTragfaehigkeitKg = convertToInt(row.get("Hublift_Tragfähigkeit_kg"));
    this.fotoSteig = convertToNull(row.get("Steig_Foto"));
    this.fotoSteig2 = convertToNull(row.get("Steig2_Foto"));
    this.fotoSonstigerSteigtyp = convertToNull(row.get("sonstigerSteigtyp_Foto"));
    this.fotoSteigGegenueber = convertToNull(row.get("SteigGegenüber_Foto"));
    this.fotoHochboardartSonstiges = convertToNull(row.get("HochbordartSonstiges_Foto"));
    this.fotoSteigbreite = convertToNull(row.get("Steigbreite_Foto"));
    this.fotoSteigbreiteEngstelle = convertToNull(row.get("Steigbreite_Engstelle_Foto"));
    this.fotoBodenindikatorenEinstiegsbereich =
        convertToNull(row.get("Bodind_Einstiegsbereich_Foto"));
    this.fotoBodenindikatorenLeitstreifen = convertToNull(row.get("Bodind_Leitstreifen_Foto"));
    this.fotoBodenindikatorenAuffindestreifen =
        convertToNull(row.get("Bodind_Auffindestreifen_Foto"));
    this.fotoUnterstand = convertToNull(row.get("Unterstand_Foto"));
    this.fotoUhr = convertToNull(row.get("Uhr_Foto"));
    this.fotoHaltesteigmast = convertToNull(row.get("Haltesteigmast_Foto"));
    this.fotoFahrzielanzeiger = convertToNull(row.get("Fahrtzielanzeger_Foto", "Fahrtzielanzeiger_Foto"));
    this.fotoFahrkartenautomat = convertToNull(row.get("Fahrkartenautomat_Foto"));
    this.fotoFahrgastinfoNichtBarrierefrei =
        convertToNull(row.get("Fahrgastinfo_nichtbarrierefrei_Foto"));
    this.fotoUhrSteig = convertToNull(row.get("Steig_Uhr_Foto"));
    this.fotoInfoNotrufsaeule = convertToNull(row.get("InfoNotrufsäule_Foto"));
    this.fotoMobileRampeLage = convertToNull(row.get("MobileRampeLage_Foto"));
    this.fotoHubliftLage = convertToNull(row.get("HubliftLage_Foto"));
    this.fotoZuwegungVon = convertToNull(row.get("Zuwegung_von_Foto"));
    this.fotoZuwegungNach = convertToNull(row.get("Zuwegung_nach_Foto"));
    for (int i = 0; i < fotoZuwegungNr.length; i++) {
      fotoZuwegungNr[i] = convertToNull(row.get("Zuwegung_Nr" + (i + 1) + "_Foto"));
    }
    for (int i = 0; i < fotoWeitere.length; i++) {
      fotoWeitere[i] = convertToNull(row.get("WeiteresFoto" + (i + 1)));
    }
  }

  /** Platform height in cm, 0 if unknown. */
  public int getSteighoeheCm() {
    return steighoehe_cm;
  }

  public String getDescription() {
    return Objects.requireNonNullElseGet(this.steig_Name, this::createHaltesteigName);
  }

  private String createHaltesteigName() {
    String[] idStringArray = getIdAsArray(super.getID());
    if (isIdArrayStringValid(idStringArray)==true){
      return "Haltesteig: " + idStringArray[4];
    }
    else return "Haltesteig: Unbekannt";}

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Steigname", steig_Name));
    info.add(new InfoObject("Bodenbelag", bodenbelag));
    info.add(new InfoObject("Steigtyp", steigtyp));
    info.add(new InfoObject("Hochbordart", hochboardart));
    info.add(new InfoObject("Steiglänge in m", "" + steiglaenge_m));
    info.add(new InfoObject("Steigbreite in cm", "" + steigbreite_cm));
    info.add(new InfoObject("Engste Stelle in cm", "" + steigbreiteEngstelle_cm));
    info.add(new InfoObject("Steighöhe in cm", "" + steighoehe_cm));
    info.add(new InfoObject("Längsneigung", "" + laengsneigung));
    info.add(new InfoObject("Querneigung", "" + querneigung));
    info.add(new InfoObject("Bodenindikatoren Einstieg", boolToString(bodenindEinstiegsbereich)));
    info.add(new InfoObject("Bodenindikatoren Leitstreifen", boolToString(bodenindLeitstreifen)));
    info.add(
        new InfoObject("Bodenindikatoren Auffindstreifen", boolToString(bodenindAuffindstreifen)));
    info.add(new InfoObject("Beleuchtung am Steig", beleuchtungAmSteig));
    info.add(new InfoObject("Sitzplätze", boolToString(sitzplaetze)));
    info.add(new InfoObject("Unterstand", boolToString(unterstand)));
    info.add(
        new InfoObject(
            "Rollstuhlfläche im Unterstand", rollstuhlflaecheImUnterstand));
    info.add(
        new InfoObject("Unterstand Kontrastelemente", boolToString(unterstandKontrastelemente)));
    info.add(new InfoObject("Unterstand Wände bodennah", boolToString(unterstandWaendeBodennah)));
    info.add(new InfoObject("Sitzplätze Summe", "" + sitzplaetzeSumme));
    info.add(new InfoObject("Abfallbehälter", boolToString(abfallbehaelter)));
    info.add(new InfoObject("Uhr", boolToString(uhr)));
    info.add(new InfoObject("Fahrzielanzeiger", boolToString(fahrzielanzeiger)));
    info.add(new InfoObject("Fahrzielanzeiger akustisch", boolToString(fahrzielanzeigerAkustisch)));
    info.add(new InfoObject("Fahrkartenautomat", boolToString(fahrkartenautomat)));
    info.add(new InfoObject("Fahrkartenautomat ID", fahrkartenautomatId));
    info.add(
        new InfoObject("Position Fahrkartenautomat", convertToPosString(posFahrkartenautomat)));
    info.add(new InfoObject("Fahrgastinfoart", fahrgastinfoart));
    info.add(new InfoObject("Fahrgastinfo korrekte Höhe", fahrgastinfoKorrekteHoehe));
    info.add(new InfoObject("Fahrgastinfo barrierefrei", fahrgastinfoBarrierefrei));
    info.add(new InfoObject("Ansagen vorhanden", boolToString(ansagenVorhanden)));
    info.add(new InfoObject("Info-/Notrufsäule", infoNotrufSaeule));
    info.add(new InfoObject("Mobile Rampe vorhanden", boolToString(mobileRampe)));
    info.add(new InfoObject("Mobile Rampe Länge in cm", "" + mobileRampeLaengeCm));
    info.add(new InfoObject("Mobile Rampe Tragfähigkeit kg", "" + mobileRampeTragfaehigkeitKg));
    info.add(new InfoObject("Hublift vorhanden", boolToString(hublift)));
    info.add(new InfoObject("Hublift Stellfläche in cm", "" + hubliftStellflaecheCm));
    info.add(new InfoObject("Hublift Tragfähigkeit kg", "" + hubliftTragfaehigkeitKg));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    return getLink(Dataset.BAHNHOEFE);
  }

  /** Photos and positions, named with the words of the dataset ("Bahnsteig" or "Steig"). */
  public ObservableList<LinkObject> getLink(Dataset dataset) {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    String platform = dataset.platform();

    link.add(new LinkObject(platform + "position OpenStreetMap", getPosLink(getPos())));
    link.add(
        new LinkObject(
            "Position Fahrkartenautomat OpenStreetMap", getPosLink(posFahrkartenautomat)));
    link.add(new LinkObject("Foto " + platform + " Richtung 1", fotoSteig));
    link.add(new LinkObject("Foto " + platform + " Richtung 2", fotoSteig2));
    link.add(new LinkObject("Foto vom Steig gegenüber", fotoSteigGegenueber));
    link.add(new LinkObject("Foto sonstiger Steigtyp", fotoSonstigerSteigtyp));
    link.add(new LinkObject("Foto Hochbordart sonstiges", fotoHochboardartSonstiges));
    link.add(new LinkObject("Foto Steigbreite", fotoSteigbreite));
    link.add(new LinkObject("Foto Steigbreite Engstelle", fotoSteigbreiteEngstelle));
    link.add(
        new LinkObject(
            "Foto Bodenindikatoren Einstiegsbereich", fotoBodenindikatorenEinstiegsbereich));
    link.add(
        new LinkObject("Foto Bodenindikatoren Leitstreifen", fotoBodenindikatorenLeitstreifen));
    link.add(
        new LinkObject(
            "Foto Bodenindikatoren Auffindestreifen", fotoBodenindikatorenAuffindestreifen));
    link.add(new LinkObject("Foto Unterstand", fotoUnterstand));
    link.add(new LinkObject("Foto Uhr", fotoUhr));
    link.add(new LinkObject(dataset == Dataset.BAHNHOEFE
        ? "Foto Haltesteigmast" : "Foto Haltestellenmast (H-Schild)", fotoHaltesteigmast));
    link.add(new LinkObject("Foto Fahrkartenautomat", fotoFahrkartenautomat));
    link.add(new LinkObject("Foto Fahrzielanzeiger", fotoFahrzielanzeiger));
    link.add(
        new LinkObject("Foto Fahrgastinfo nicht barrierefrei", fotoFahrgastinfoNichtBarrierefrei));
    link.add(new LinkObject("Foto Info-/Notrufsäule", fotoInfoNotrufsaeule));
    link.add(new LinkObject("Foto Mobile Rampe", fotoMobileRampeLage));
    link.add(new LinkObject("Foto Hublift", fotoHubliftLage));
    link.add(new LinkObject("Foto Zuwegung von", fotoZuwegungVon));
    link.add(new LinkObject("Foto Zuwegung nach", fotoZuwegungNach));
    for (int i = 0; i < fotoZuwegungNr.length; i++) {
      link.add(new LinkObject("Foto Zuwegung " + (i + 1), fotoZuwegungNr[i]));
    }
    for (int i = 0; i < fotoWeitere.length; i++) {
      link.add(new LinkObject("Weiteres Foto " + (i + 1), fotoWeitere[i]));
    }
    return link;
  }
}
