package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class ToiletteObject extends ObjectTemplate {
  private boolean rollstuhltauglich;
  private boolean rollstuhltauglichAlle;
  private boolean schluesselEurokey;
  private boolean schluesselLokal;
  private String oeffnungszeiten;
  private String notizSchluesselLokal;
  private String foto;
  private String fotoOeffungszeiten;
  private String fotoNutzungsbedingungen;
  private String fotoUmgebung1;
  private String fotoUmgebung2;

  public ToiletteObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.rollstuhltauglich = convertToBool(row.get("rollstuhltauglich"));
    this.rollstuhltauglichAlle = convertToBool(row.get("rollstuhltauglichAlle"));
    this.schluesselEurokey = convertToBool(row.get("SchluesselEurokey"));
    this.schluesselLokal = convertToBool(row.get("SchluesselLokal"));
    this.oeffnungszeiten = convertToNull(row.get("Oeffnungszeiten"));
    this.notizSchluesselLokal = convertToNull(row.get("Lokalschluessel_Notiz"));
    this.foto = convertToNull(row.get("Toilette_Foto"));
    this.fotoOeffungszeiten = convertToNull(row.get("Oeffnungszeiten_Foto"));
    this.fotoNutzungsbedingungen = convertToNull(row.get("Nutzungsbedingungen_Foto"));
    this.fotoUmgebung1 = convertToNull(row.get("Umgebung1_Foto"));
    this.fotoUmgebung2 = convertToNull(row.get("Umgebung2_Foto"));
    this.fotoToShow = this.foto;
  }

  public boolean isRollstuhltauglich() {
    return rollstuhltauglich;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Rollstuhltauglich", boolToString(this.rollstuhltauglich)));
    info.add(
        new InfoObject("Rollstuhltauglich für alle", boolToString(this.rollstuhltauglichAlle)));
    info.add(new InfoObject("Eurokey", boolToString(this.schluesselEurokey)));
    info.add(new InfoObject("Lokaler Schlüssel", boolToString(this.schluesselLokal)));
    info.add(new InfoObject("Öffnungszeiten", this.oeffnungszeiten));
    info.add(new InfoObject("Notiz Schlüssel lokal", this.notizSchluesselLokal));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMap", getPosLink(getPos())));
    link.add(new LinkObject("Foto Toilette", this.foto));
    link.add(new LinkObject("Foto Öffnungszeiten", this.fotoOeffungszeiten));
    link.add(new LinkObject("Foto Nutzungsbedingungen", this.fotoNutzungsbedingungen));
    link.add(new LinkObject("Foto Umgebung 1", this.fotoUmgebung1));
    link.add(new LinkObject("Foto Umgebung 2", this.fotoUmgebung2));
    return link;
  }

  public String getDescription() {
    return oeffnungszeiten;
  }
}
