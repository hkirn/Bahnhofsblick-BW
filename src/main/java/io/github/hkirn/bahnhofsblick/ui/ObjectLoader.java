package io.github.hkirn.bahnhofsblick.ui;

import io.github.hkirn.bahnhofsblick.data.*;
import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.net.URL;

public class ObjectLoader {
    private final MainController controller;
    private StationManager manager;
    private final VBox vboxRight;
    private final Label lbl_hstName;

    public ObjectLoader(MainController controller, StationManager manager,
                        VBox vboxRight, Label lbl_hstName){
        this.controller = controller;
        this.manager = manager;
        this.vboxRight = vboxRight;
        this.lbl_hstName = lbl_hstName;
    }

    /** After switching between stations and bus stops. */
    void setManager(StationManager manager) {
        this.manager = manager;
    }

    protected void loadObject(VBox infoDisplay, String id) {
        //System.out.println("btnSelect pressed");
        controller.setAllButtonStateDisable(true);
        //System.out.println(controller.activeObject);
        switch (controller.activeObject) {
            case "Haltesteig" -> refreshHaltesteig(infoDisplay, id);
            case "Aufzug" -> refreshAufzug(infoDisplay, id);
            case "Engstelle" -> refreshEngstelle(infoDisplay, id);
            case "Fahrkartenautomat" -> refreshFahrkartenautomat(infoDisplay, id);
            case "Fahrradanlage" -> refreshFahrradanlage(infoDisplay, id);
            case "Gleisquerung" -> refreshGleisquerung(infoDisplay, id);
            case "Informationsstelle" -> refreshInformationsstelle(infoDisplay, id);
            case "Leihradanlage" -> refreshLeihradanlage(infoDisplay, id);
            case "Parkplatz" -> refreshParkplatz(infoDisplay, id);
            case "Rampe" -> refreshRampe(infoDisplay, id);
            case "Rolltreppe" -> refreshRolltreppe(infoDisplay, id);
            case "Stationsplan" -> refreshStationsplan(infoDisplay, id);
            case "Taxi" -> refreshTaxi(infoDisplay, id);
            case "Toilette" -> refreshToilette(infoDisplay, id);
            case "Treppe" -> refreshTreppe(infoDisplay, id);
            case "Tuer" -> refreshTuer(infoDisplay, id);
            case "Verkaufsstelle" -> refreshVerkaufsstelle(infoDisplay, id);
            case "Weg" -> refreshWeg(infoDisplay, id);
        }
    }

    protected void refreshStation(HaltestelleObject haltestelleObject) {
        vboxRight.getChildren().clear();
        lbl_hstName.setText(haltestelleObject.getHST_Name());
        controller.showLink(haltestelleObject.getFotoToShow());
        controller.showStationSummary(haltestelleObject);
        controller.createMenuFooter(haltestelleObject.getInfo(), haltestelleObject.getLink());
    }

    /**
     * Returns the URL the WebView should load for a link of the data model:
     * <ul>
     *   <li>a position ("geo:lat,lon") opens the bundled Leaflet map (map/map.html),</li>
     *   <li>links to the internal host that appeared in some dataset versions are replaced by the
     *       public one,</li>
     *   <li>a missing link (object without photo and position) shows an empty page.</li>
     * </ul>
     */
    static String toWebViewUrl(String link) {
        if (link == null || link.isBlank()) {
            return "about:blank";
        }
        if (link.startsWith("geo:")) {
            URL map = ObjectLoader.class.getResource("/map/map.html");
            if (map == null) {
                return "about:blank";
            }
            return map.toExternalForm() + "#" + link.substring("geo:".length());
        }
        String internalHost = "http://10.70.190.33";
        if (link.startsWith(internalHost)) {
            return "https://mobidata-bw.de" + link.substring(internalHost.length());
        }
        return link;
    }

    /**
     * Returns the URL to open a link of the data model in the web browser: photos directly, a
     * position ("geo:lat,lon") on openstreetmap.org. Null if there is nothing to open.
     */
    static String toBrowserUrl(String link) {
        if (link == null || link.isBlank()) {
            return null;
        }
        if (link.startsWith("geo:")) {
            String[] latLon = link.substring("geo:".length()).split(",");
            if (latLon.length < 2) {
                return null;
            }
            String lat = latLon[0].trim();
            String lon = latLon[1].trim();
            return "https://www.openstreetmap.org/?mlat=" + lat + "&mlon=" + lon
                    + "#map=19/" + lat + "/" + lon;
        }
        String url = toWebViewUrl(link);
        return url.startsWith("http://") || url.startsWith("https://") ? url : null;
    }

    private void refreshHaltesteig(VBox infoDisplay, String id) {
        //System.out.println(id);
        HaltesteigObject foundObject =
                manager.searchHaltesteigById(id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        // elements along the platform (stop signs, stairs, roof ...) after the platform's own data
        ObservableList<InfoObject> info = foundObject.getInfo();
        ObservableList<LinkObject> links = foundObject.getLink(manager.getDataset());
        for (BahnsteigelementObject element : manager.getBahnsteigelemente(foundObject)) {
            info.add(element.getPlatformInfo());
            LinkObject photo = element.getPlatformPhoto();
            if (photo != null) {
                links.add(photo);
            }
        }
        controller.createMenuFooter(info, links);
    }

    private void refreshAufzug(VBox infoDisplay, String id) {
        //System.out.println(id);
        AufzugObject foundObject =
                manager.searchAufzugById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshEngstelle(VBox infoDisplay, String id) {
        //System.out.println(id);
        EngstelleObject foundObject =
                manager.searchEngstelleById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshFahrkartenautomat(VBox infoDisplay, String id) {
        //System.out.println(id);
        FahrkartenautomatObject foundObject =
                manager.searchFahrkartenautomatById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshFahrradanlage(VBox infoDisplay, String id) {
        //System.out.println(id);
        FahrradanlageObject foundObject =
                manager.searchFahrradanlageById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshGleisquerung(VBox infoDisplay, String id) {
        //System.out.println(id);
        GleisquerungObject foundObject =
                manager.searchGleisquerungById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshInformationsstelle(VBox infoDisplay, String id) {
        //System.out.println(id);
        InformationsstelleObject foundObject =
                manager.searchInformationsstelleById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshLeihradanlage(VBox infoDisplay, String id) {
        //System.out.println(id);
        LeihradanlageObject foundObject =
                manager.searchLeihradanlageById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshParkplatz(VBox infoDisplay, String id) {
        //System.out.println(id);
        ParkplatzObject foundObject =
                manager.searchParkplatzById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshRampe(VBox infoDisplay, String id) {
        //System.out.println(id);
        RampeObject foundObject =
                manager.searchRampeById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshRolltreppe(VBox infoDisplay, String id) {
        //System.out.println(id);
        RolltreppeObject foundObject =
                manager.searchRolltreppeById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshStationsplan(VBox infoDisplay, String id) {
        //System.out.println(id);
        StationsplanObject foundObject =
                manager.searchStationsplanById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshTaxi(VBox infoDisplay, String id) {
        //System.out.println(id);
        TaxiObject foundObject =
                manager.searchTaxiById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshToilette(VBox infoDisplay, String id) {
        //System.out.println(id);
        ToiletteObject foundObject =
                manager.searchToiletteById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshTreppe(VBox infoDisplay, String id) {
        //System.out.println(id);
        TreppeObject foundObject =
                manager.searchTreppeById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshTuer(VBox infoDisplay, String id) {
        //System.out.println(id);
        TuerObject foundObject =
                manager.searchTuerById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshVerkaufsstelle(VBox infoDisplay, String id) {
        //System.out.println(id);
        VerkaufsstelleObject foundObject =
                manager.searchVerkaufsstelleById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }

    private void refreshWeg(VBox infoDisplay, String id) {
        //System.out.println(id);
        WegObject foundObject =
                manager.searchWegById(
                        id);
        controller.showLink(foundObject.getFotoToShow());
        infoDisplay.getChildren().clear();
        controller.createMenuFooter(foundObject.getInfo(), foundObject.getLink());
    }
}
