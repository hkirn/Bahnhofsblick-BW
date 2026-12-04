package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class RolltreppeObject extends ObjectTemplate {
  private String transportrichtung;
  private boolean wechselnd;
  private int laufzeit;
  private String verbindungsfunktion;
  private String fotoRolltreppe;
  private String fotoRolltreppeId;
  private String fotoRolltreppeRichtung1;
  private String fotoRolltreppeRichtung2;

  public RolltreppeObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.transportrichtung = convertToNull(row.get("Transportrichtung"));
    this.wechselnd = convertToBool(row.get("Wechselnde_Richtung"));
    this.laufzeit = convertToInt(row.get("Laufzeit_sek"));
    this.verbindungsfunktion = convertToNull(row.get("Verbindungsfunktion"));
    this.fotoRolltreppe = convertToNull(row.get("Rolltreppe_Foto"));
    this.fotoRolltreppeId = convertToNull(row.get("Rolltreppe_ID_Foto"));
    this.fotoRolltreppeRichtung1 = convertToNull(row.get("Richtung1_Foto"));
    this.fotoRolltreppeRichtung2 = convertToNull(row.get("Richtung2_Foto"));
    this.fotoToShow = this.fotoRolltreppe;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Transportrichtung", this.transportrichtung));
    info.add(new InfoObject("Laufrichtung kann wechseln", boolToString(this.wechselnd)));
    info.add(new InfoObject("Laufzeit in sec", "" + this.laufzeit));
    info.add(new InfoObject("Verbindungsfunktion", this.verbindungsfunktion));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Rolltreppe", this.fotoRolltreppe));
    link.add(new LinkObject("Foto ID Rolltreppe", this.fotoRolltreppeId));
    link.add(new LinkObject("Foto Rolltreppe Richtung 1", this.fotoRolltreppeRichtung1));
    link.add(new LinkObject("Foto Rolltreppe Richtung 2", this.fotoRolltreppeRichtung2));
    return link;
  }

  public String getDescription() {
    return verbindungsfunktion;
  }
}
