package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class InformationsstelleObject extends ObjectTemplate {
  private String infostelleName;
  private boolean stufenfrei;
  private String fotoInfostelle;
  private String fotoInfostelleEingang;
  private String fotoInfostelleWeg;
  private String fotoInfostelleOeffungszeiten;

  public InformationsstelleObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.infostelleName = convertToNull(row.get("InfostelleName"));
    this.stufenfrei = convertToBool(row.get("stufenfrei"));
    this.fotoInfostelle = convertToNull(row.get("Infostelle_Foto"));
    this.fotoInfostelleEingang = convertToNull(row.get("InfostelleEingang_Foto"));
    this.fotoInfostelleWeg = convertToNull(row.get("InfostelleWeg_Foto"));
    this.fotoInfostelleOeffungszeiten = convertToNull(row.get("InfostelleOeffnungszeiten_Foto"));
    this.fotoToShow = this.fotoInfostelle;
  }

  public String getDescription() {
    return infostelleName;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Bezeichnung Informationsstelle", this.infostelleName));
    info.add(new InfoObject("Zugang Stufenfrei", boolToString(this.stufenfrei)));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Informationsstelle", this.fotoInfostelle));
    link.add(new LinkObject("Foto Eingang Informationsstelle", this.fotoInfostelleEingang));
    link.add(new LinkObject("Foto Weg zu Informationsstelle", this.fotoInfostelleWeg));
    link.add(new LinkObject("Foto Öffnungszeiten", this.fotoInfostelleOeffungszeiten));
    return link;
  }
}
