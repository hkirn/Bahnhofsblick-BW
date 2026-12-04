package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class StationsplanObject extends ObjectTemplate {
  private boolean planTaktil;
  private boolean akustischeAusgabe;
  private String bodenindikatoren;
  private String foto;
  private String fotoUmgebung;

  public StationsplanObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.planTaktil = convertToBool(row.get("PlanTaktil"));
    this.akustischeAusgabe = convertToBool(row.get("akustischeAusgabe"));
    this.bodenindikatoren = convertToNull(row.get("Bodenindikatorart"));
    this.foto = convertToNull(row.get("Foto"));
    this.fotoUmgebung = convertToNull(row.get("FotoUmgebung"));
    this.fotoToShow = this.foto;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Taktil ertastbarer Plan", boolToString(this.planTaktil)));
    info.add(new InfoObject("akustische Ausgabe", boolToString(this.akustischeAusgabe)));
    info.add(new InfoObject("Art der Bodenindikatoren", this.bodenindikatoren));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Plan", this.foto));
    link.add(new LinkObject("Foto Umgebung", this.fotoUmgebung));
    return link;
  }

  public String getDescription() {
    return "keine weiteren Informationen verfügbar";
  }
}
