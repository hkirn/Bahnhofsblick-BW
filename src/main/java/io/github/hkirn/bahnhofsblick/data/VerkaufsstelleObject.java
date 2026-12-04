package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class VerkaufsstelleObject extends ObjectTemplate {
  private String verkaufsstelleName;
  private boolean stufenfrei;
  private String foto;
  private String fotoEingang;
  private String fotoOeffnungszeiten;
  private String fotoWeg;

  public VerkaufsstelleObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.verkaufsstelleName = convertToNull(row.get("VerkaufsstelleName"));
    this.stufenfrei = convertToBool(row.get("stufenfrei"));
    this.foto = convertToNull(row.get("Verkaufsstelle_Foto"));
    this.fotoEingang = convertToNull(row.get("VerkaufsstelleEingang_Foto"));
    this.fotoOeffnungszeiten = convertToNull(row.get("VerkaufsstelleOeffnungszeiten_Foto"));
    this.fotoWeg = convertToNull(row.get("VerkaufsstelleWeg_Foto"));
    this.fotoToShow = this.foto;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Bezeichnung", this.verkaufsstelleName));
    info.add(new InfoObject("Stufenfrei", boolToString(this.stufenfrei)));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Verkaufsstelle", this.foto));
    link.add(new LinkObject("Foto Eingang", this.fotoEingang));
    link.add(new LinkObject("Foto Öffnungszeiten", this.fotoOeffnungszeiten));
    link.add(new LinkObject("Foto Weg zu Verkaufsstelle", this.fotoWeg));
    return link;
  }

  public String getDescription() {
    return this.verkaufsstelleName;
  }
}
