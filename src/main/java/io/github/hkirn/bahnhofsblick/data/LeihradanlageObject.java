package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class LeihradanlageObject extends ObjectTemplate {
  private String anlageArt;
  private String notizen;
  private String foto;

  public LeihradanlageObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.anlageArt = convertToNull(row.get("Anlage_Art"));
    this.notizen = convertToNull(row.get("Notizen"));
    this.foto = convertToNull(row.get("Foto"));
    this.fotoToShow = this.foto;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Art der Anlage", this.anlageArt));
    info.add(new InfoObject("Notizen", this.notizen));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto", this.foto));
    return link;
  }

  public String getDescription() {
    return notizen;
  }
}
