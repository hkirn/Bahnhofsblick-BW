package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class FahrkartenautomatObject extends ObjectTemplate {
  private String kartenautomatenId;
  private boolean entwerterVorhanden;
  private String fotoKartenautomat;
  private String fotoTicketvalidator;

  public FahrkartenautomatObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.kartenautomatenId = convertToNull(row.get("Kartenautomat_ID"));
    this.entwerterVorhanden = convertToBool(row.get("Entwerter_vorhanden"));
    this.fotoKartenautomat = convertToNull(row.get("Kartenautomat_Foto"));
    this.fotoTicketvalidator = convertToNull(row.get("Ticketvalidator_Foto"));
    this.fotoToShow = this.fotoKartenautomat;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Fahrkartenautomat Id", this.kartenautomatenId));
    info.add(new InfoObject("Entwerter vorhanden", boolToString(this.entwerterVorhanden)));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Fahrkartenautomat", this.fotoKartenautomat));
    link.add(new LinkObject("Foto Ticketvalidator", this.fotoTicketvalidator));
    return link;
  }

  public String getDescription() {
    return kartenautomatenId;
  }
}
