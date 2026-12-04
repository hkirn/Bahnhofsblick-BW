package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class TaxiObject extends ObjectTemplate {
  private String foto;
  private String fotoWegZurHaltestelle;

  public TaxiObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.foto = convertToNull(row.get("Taxistand_Foto"));
    this.fotoWegZurHaltestelle = convertToNull(row.get("TaxistandWegzurHaltestelle_Foto"));
    this.fotoToShow = this.foto;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Taxistand", this.foto));
    link.add(new LinkObject("Foto Weg zur Haltestelle", this.fotoWegZurHaltestelle));
    return link;
  }

  public String getDescription() {
    return "keine weiteren Informationen verfügbar";
  }
}
