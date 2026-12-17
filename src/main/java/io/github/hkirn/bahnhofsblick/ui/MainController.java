package io.github.hkirn.bahnhofsblick.ui;

import io.github.hkirn.bahnhofsblick.model.*;
import io.github.hkirn.bahnhofsblick.data.*;
import io.github.hkirn.bahnhofsblick.model.InfoObject;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.IndexedCell;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.skin.VirtualFlow;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    protected StationManager manager;
    private HaltestelleObject haltestelleObject;
    private final TableViewCreator tableViewCreator = new TableViewCreator(this);

    public MainController() {
        this.manager = new StationManager();
    }

    @FXML
    private Label lbl_hstName;
    @FXML
    private StackPane pane_pictureView;
    @FXML
    private VBox vboxRight;

    @FXML
    private Button btn_displayHaltesteig;
    @FXML
    private Button btn_displayAufzug;
    @FXML
    private Button btn_displayEngstelle;
    @FXML
    private Button btn_displayFahrkartenautomat;
    @FXML
    private Button btn_displayFahrradanlage;
    @FXML
    private Button btn_displayGleisquerung;
    @FXML
    private Button btn_displayInformationsstelle;
    @FXML
    private Button btn_displayLeihradanlage;
    @FXML
    private Button btn_displayParkplatz;
    @FXML
    private Button btn_displayRampe;
    @FXML
    private Button btn_displayRolltreppe;
    @FXML
    private Button btn_displayStationsplan;
    @FXML
    private Button btn_displayTaxi;
    @FXML
    private Button btn_displayToilette;
    @FXML
    private Button btn_displayTreppe;
    @FXML
    private Button btn_displayTuer;
    @FXML
    private Button btn_displayVerkaufsstelle;
    @FXML
    private Button btn_displayWeg;
    @FXML
    private Button btn_otherStation;
    @FXML
    private Button btn_back;
    @FXML
    private Button btn_license;
    @FXML
    private Label lbl_status;
    @FXML
    private ProgressIndicator progress_loading;

    /** All object types of the dataset, as used by StationManager.getObjekteList. */
    private static final String[] OBJECT_TYPES = {
            "Haltesteig", "Aufzug", "Engstelle", "Fahrkartenautomat", "Fahrradanlage", "Gleisquerung",
            "Informationsstelle", "Leihradanlage", "Parkplatz", "Rampe", "Rolltreppe", "Stationsplan",
            "Taxi", "Toilette", "Treppe", "Tuer", "Verkaufsstelle", "Weg"};

    private TableView<InfoObject> infoObjectTableView;
    protected WebView webView;
    private VBox infoDisplay;
    protected String activeObject;
    private ObjectLoader objectLoader;
    private TextField textFieldSearchStationByTown;
    // The station selection is built once and shown again on "Bahnhof wechseln"
    private TableView<InfoObject> stationTableView;
    private HBox stationSelectFooter;
    private int stationListTopIndex;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        webView = new WebView();
        // OpenStreetMap's tile usage policy asks applications to identify themselves.
        webView.getEngine().setUserAgent(webView.getEngine().getUserAgent()
                + " Bahnhofsblick-BW (+https://github.com/hkirn/Bahnhofsblick-BW)");
        URL url = MainController.class.getResource("/startscreen.html");
        webView.getEngine().load(String.valueOf(url));
        pane_pictureView.getChildren().add(webView);
        onActionBtnOtherStationPressed();
        btn_back.setDisable(true);
        objectLoader =
                new ObjectLoader(
                        this, this.manager, vboxRight, lbl_hstName, webView);
    }

    @FXML
    protected void onActionBtnLicensePressed() {
        //System.out.println("displayLicence pressed");
        URL url = MainController.class.getResource("/license.html");
        //System.out.println(url);
        webView.getEngine().load(String.valueOf(url));
    }

    @FXML
    protected void onActionBtnDisplayHaltesteig() {
        //System.out.println("displayHaltesteig pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Haltesteig";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayAufzug() {
        //System.out.println("displayHaltesteig pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Aufzug";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayEngstelle() {
        //System.out.println("displayEngstelle pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Engstelle";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayFahrkartenautomat() {
        //System.out.println("displayEngstelle pressed");
        setAllButtonStateDisable(true);
        activeObject = "Fahrkartenautomat";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayFahrradanlage() {
        //System.out.println("displayEngstelle pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Fahrradanlage";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayGleisquerung() {
        //System.out.println("displayGleisquerung pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Gleisquerung";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayInformationsstelle() {
        //System.out.println("displayInformationsstelle pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Informationsstelle";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayLeihradanlage() {
        //System.out.println("displayInformationsstelle pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Leihradanlage";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayParkplatz() {
        //System.out.println("displayParkplatz pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Parkplatz";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayRampe() {
        //System.out.println("displayRampe pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Rampe";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayRolltreppe() {
        //System.out.println("displayRolltreppe pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Rolltreppe";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayStationsplan() {
        //System.out.println("displayStationsplan pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Stationsplan";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayTaxi() {
        //System.out.println("displayTaxi pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Taxi";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayToilette() {
        //System.out.println("displayToilette pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Toilette";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayTreppe() {
        //System.out.println("displayTreppe pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Treppe";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayTuer() {
        //System.out.println("displayTuer pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Tuer";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayVerkaufsstelle() {
        //System.out.println("displayVerkaufsstelle pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Verkaufsstelle";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnDisplayWeg() {
        //System.out.println("displayInformationsstelle pressed");
        setAllButtonStateDisable(true);
        this.activeObject = "Weg";
        vboxRight.getChildren().clear();
        this.infoObjectTableView =
                tableViewCreator.createClickableObjectInfoTableView(
                        manager.getObjekteList(this.haltestelleObject.getID(), this.activeObject),
                        200,
                        vboxRight);
        createMenuFooter(null, null);
    }

    @FXML
    protected void onActionBtnOtherStationPressed() {
        setAllButtonStateDisable(true);
        if (stationTableView == null) {
            createStationSelection();
        }
        // Reuse the station list built before, so search text, sort order, selection and
        // scroll position are the same as when the user left it.
        vboxRight.getChildren().setAll(textFieldSearchStationByTown, stationTableView, stationSelectFooter);
        infoObjectTableView = stationTableView;
        if (stationListTopIndex > 0) {
            int topIndex = stationListTopIndex;
            Platform.runLater(() -> stationTableView.scrollTo(topIndex));
        }
        textFieldSearchStationByTown.requestFocus();
    }

    private void createStationSelection() {
        VBox container = new VBox();

        textFieldSearchStationByTown = new TextField();
        textFieldSearchStationByTown.getStyleClass().add("search-field");
        textFieldSearchStationByTown.setPromptText("Ort oder Bahnhof suchen, z. B. Stuttgart oder Schwabstraße");
        container.getChildren().add(textFieldSearchStationByTown);

        stationTableView =
                tableViewCreator.createStationSelectInfoTableView(
                        manager.getHaltestelleList(null), container);
        stationTableView.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                openSelectedStation();
            }
        });

        // Live search: the list is filtered while typing
        textFieldSearchStationByTown.textProperty().addListener((observable, oldText, newText) -> {
            stationTableView.setItems(manager.getHaltestelleList(newText));
            stationTableView.sort();
            stationListTopIndex = 0;
        });
        // Enter opens the selected station, or the only one found
        textFieldSearchStationByTown.setOnAction(event -> {
            if (stationTableView.getSelectionModel().isEmpty() && stationTableView.getItems().size() == 1) {
                stationTableView.getSelectionModel().selectFirst();
            }
            openSelectedStation();
        });

        Button btnOk = new Button("Bahnhof anzeigen");
        btnOk.getStyleClass().add("accent");
        btnOk.disableProperty().bind(stationTableView.getSelectionModel().selectedItemProperty().isNull());
        btnOk.setOnAction(event -> openSelectedStation());
        Label hint = new Label("Bahnhof auswählen und anzeigen (oder doppelt anklicken)");
        hint.getStyleClass().add("status-label");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        stationSelectFooter = new HBox(8, hint, spacer, btnOk);
        stationSelectFooter.setAlignment(Pos.CENTER_LEFT);
    }

    /** Index of the first row that is (at least partly) visible in the station list. */
    private int firstVisibleStationIndex() {
        if (stationTableView.lookup(".virtual-flow") instanceof VirtualFlow<?> flow) {
            IndexedCell<?> cell = flow.getFirstVisibleCell();
            if (cell != null) {
                return cell.getIndex();
            }
        }
        return 0;
    }

    @FXML
    protected void onActionBtnBackPressed() {
        objectLoader.refreshStation(haltestelleObject);
    }

    private void openSelectedStation() {
        InfoObject selected = stationTableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            stationListTopIndex = firstVisibleStationIndex();
            openStation(manager.searchById(selected.getInfoType()));
        }
    }

    /**
     * Loads all object lists of the dataset in the background (on first use this downloads the
     * CSV files), then shows the station. The window stays responsive meanwhile.
     */
    private void openStation(HaltestelleObject station) {
        haltestelleObject = station;
        setAllButtonStateDisable(true);
        btn_back.setDisable(true);
        vboxRight.setDisable(true);
        lbl_hstName.setText(station.getHST_Name());
        showLoading("Daten werden geladen …");

        Task<Void> loadTask = new Task<>() {
            @Override
            protected Void call() {
                for (String type : OBJECT_TYPES) {
                    manager.getObjekteList(station.getID(), type);
                }
                return null;
            }
        };
        loadTask.setOnSucceeded(event -> {
            hideLoading();
            vboxRight.setDisable(false);
            objectLoader.refreshStation(station);
        });
        loadTask.setOnFailed(event -> {
            hideLoading();
            vboxRight.setDisable(false);
            btn_otherStation.setDisable(false);
            lbl_status.setText("Die Daten konnten nicht geladen werden.");
            loadTask.getException().printStackTrace();
        });
        Thread loader = new Thread(loadTask, "dataset-loader");
        loader.setDaemon(true);
        loader.start();
    }

    private void showLoading(String text) {
        progress_loading.setVisible(true);
        progress_loading.setManaged(true);
        lbl_status.setText(text);
    }

    private void hideLoading() {
        progress_loading.setVisible(false);
        progress_loading.setManaged(false);
        lbl_status.setText("");
    }

    protected void loadObject() {
        if (infoObjectTableView.getSelectionModel().getSelectedItem() != null) {
            objectLoader.loadObject(infoDisplay, infoObjectTableView.getSelectionModel().getSelectedItem().getInfoType());
        }
    }

    protected void createMenuFooter(
            ObservableList<InfoObject> infoObjectsListToShow,
            ObservableList<LinkObject> linkObjectsListToShow) {
        // replace the detail area of the previously selected object instead of adding another one
        if (infoDisplay != null) {
            vboxRight.getChildren().remove(infoDisplay);
        }
        infoDisplay = new VBox(8);
        VBox.setVgrow(infoDisplay, Priority.ALWAYS);
        vboxRight.getChildren().add(infoDisplay);
        tableViewCreator.createInfoObjectInfoTableView(infoObjectsListToShow, 400, infoDisplay);
        tableViewCreator.createLinkListView(linkObjectsListToShow, infoDisplay);
        setAllButtonStateDisable(false);
    }

    private ArrayList<Button> createButtonList() {
        ArrayList<Button> arrayListButton = new ArrayList<>();
        arrayListButton.add(btn_displayHaltesteig);
        arrayListButton.add(btn_displayAufzug);
        arrayListButton.add(btn_displayEngstelle);
        arrayListButton.add(btn_displayFahrkartenautomat);
        arrayListButton.add(btn_displayFahrradanlage);
        arrayListButton.add(btn_displayGleisquerung);
        arrayListButton.add(btn_displayInformationsstelle);
        arrayListButton.add(btn_displayLeihradanlage);
        arrayListButton.add(btn_displayParkplatz);
        arrayListButton.add(btn_displayRampe);
        arrayListButton.add(btn_displayRolltreppe);
        arrayListButton.add(btn_displayStationsplan);
        arrayListButton.add(btn_displayTaxi);
        arrayListButton.add(btn_displayToilette);
        arrayListButton.add(btn_displayTreppe);
        arrayListButton.add(btn_displayTuer);
        arrayListButton.add(btn_displayVerkaufsstelle);
        arrayListButton.add(btn_displayWeg);
        arrayListButton.add(btn_otherStation);
        return arrayListButton;
    }

    void setAllButtonStateDisable(boolean state) {
        if (state) {
            for (Button button : createButtonList()) {
                button.setDisable(true);
            }
        } else {
            for (Button button : createButtonList()) {
                button.setDisable(true);
            }
            checkObjectListAndActivateButtons();
            lbl_status.setText("");
        }
    }

    private void checkObjectListAndActivateButtons() {
        btn_displayHaltesteig.setDisable(false);
        if (manager.getObjekteList(haltestelleObject.getID(), "Aufzug").size() > 0) {
            btn_displayAufzug.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Engstelle").size() > 0) {
            btn_displayEngstelle.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Fahrkartenautomat").size() > 0) {
            btn_displayFahrkartenautomat.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Fahrradanlage").size() > 0) {
            btn_displayFahrradanlage.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Gleisquerung").size() > 0) {
            btn_displayGleisquerung.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Informationsstelle").size() > 0) {
            btn_displayInformationsstelle.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Leihradanlage").size() > 0) {
            btn_displayLeihradanlage.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Parkplatz").size() > 0) {
            btn_displayParkplatz.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Rampe").size() > 0) {
            btn_displayRampe.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Rolltreppe").size() > 0) {
            btn_displayRolltreppe.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Stationsplan").size() > 0) {
            btn_displayStationsplan.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Taxi").size() > 0) {
            btn_displayTaxi.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Toilette").size() > 0) {
            btn_displayToilette.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Treppe").size() > 0) {
            btn_displayTreppe.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Tuer").size() > 0) {
            btn_displayTuer.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Verkaufsstelle").size() > 0) {
            btn_displayVerkaufsstelle.setDisable(false);
        }
        if (manager.getObjekteList(haltestelleObject.getID(), "Weg").size() > 0) {
            btn_displayWeg.setDisable(false);
        }
        btn_otherStation.setDisable(false);
        btn_back.setDisable(false);
    }
}
