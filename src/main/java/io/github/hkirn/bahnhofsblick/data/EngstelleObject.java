package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class EngstelleObject extends ObjectTemplate {
  private int durchgangsbreiteCm;
  private int bewegungsflaecheCm;
  private String fotoEngstelle;
  private String fotoWegEngstelle1;
  private String fotoWegEngstelle2;

  public EngstelleObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    durchgangsbreiteCm = convertToInt(row.get("Durchgangsbreite_cm"));
    bewegungsflaecheCm = convertToInt(row.get("Bewegungsflaeche_cm"));
    fotoEngstelle = convertToNull(row.get("Engstelle_Foto"));
    fotoWegEngstelle1 = convertToNull(row.get("Weg1_Foto"));
    fotoWegEngstelle2 = convertToNull(row.get("Weg2_Foto"));
    this.fotoToShow = this.fotoEngstelle;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Durchgangsbreite in cm", "" + durchgangsbreiteCm));
    info.add(new InfoObject("Bewegungsfläche in cm", "" + bewegungsflaecheCm));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMap", getPosLink(getPos())));
    link.add(new LinkObject("Foto Engstelle", fotoEngstelle));
    link.add(new LinkObject("Foto Weg zur Engstelle 1", fotoWegEngstelle1));
    link.add(new LinkObject("Foto Weg zur Engstelle 2", fotoWegEngstelle2));
    return link;
  }

  public String getDescription() {
    return "keine Beschreibung verfügbar";
  }
}
