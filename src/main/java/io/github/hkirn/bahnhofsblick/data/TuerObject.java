package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class TuerObject extends ObjectTemplate {
  private String tuerart;
  private String oeffnungsart;
  private int tuerbreite;
  private String foto;

  public TuerObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.tuerart = convertToNull(row.get("Tuerart"));
    this.oeffnungsart = convertToNull(row.get("Oeffnungsart"));
    this.tuerbreite = convertToInt(row.get("Tuerbreite_cm"));
    this.foto = convertToNull(row.get("Foto"));
    this.fotoToShow = this.foto;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Türart", this.tuerart));
    info.add(new InfoObject("Öffnungsart", this.oeffnungsart));
    info.add(new InfoObject("Türbreite", "" + this.tuerbreite));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Tür", this.foto));
    return link;
  }

  public String getDescription() {
    return this.tuerart;
  }
}
