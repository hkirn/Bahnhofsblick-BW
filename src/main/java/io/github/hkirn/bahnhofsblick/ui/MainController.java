package io.github.hkirn.bahnhofsblick.ui;

import io.github.hkirn.bahnhofsblick.model.*;
import io.github.hkirn.bahnhofsblick.data.*;
import io.github.hkirn.bahnhofsblick.model.InfoObject;
import javafx.application.HostServices;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.concurrent.Worker;
import atlantafx.base.theme.PrimerDark;
import atlantafx.base.theme.PrimerLight;
import atlantafx.base.theme.Styles;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.IndexedCell;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;
import javafx.scene.control.skin.VirtualFlow;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextInputControl;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;

import java.net.URL;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainController implements Initializable {
    protected StationManager manager;
    private HaltestelleObject haltestelleObject;
    private final TableViewCreator tableViewCreator = new TableViewCreator(this);

    // one StationManager per dataset, created when the dataset is first shown
    private final Map<Dataset, StationManager> managers = new EnumMap<>(Dataset.class);

    public MainController() {
        this.manager = new StationManager(settings.getDataset());
        managers.put(manager.getDataset(), manager);
    }

    @FXML
    private Label lbl_stationCaption;
    @FXML
    private Label lbl_equipment;
    @FXML
    private Label lbl_platformGroup;
    @FXML
    private Label lbl_hstName;
    @FXML
    private Label lbl_hstPlace;
    @FXML
    private Hyperlink link_update;
    @FXML
    private CheckMenuItem menu_darkTheme;
    @FXML
    private CheckMenuItem menu_checkUpdates;
    private final Settings settings = new Settings();
    private Scene scene;
    private HBox recentStationsBar;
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
    private Button btnOk;
    private Label hint;
    // "Bahnhöfe / Haltestellen (Bus, Stadtbahn)" above the station list
    private HBox datasetSwitch;
    private final Map<Dataset, ToggleButton> datasetButtons = new EnumMap<>(Dataset.class);
    private Label lblDataDate;
    private int stationListTopIndex;
    // Arrows on the picture: photos and positions of the selected object, see setLinkSequence
    private Button btnPicturePrev;
    private Button btnPictureNext;
    private Label lblPictureCaption;
    private Button btnPictureOpen;
    private HostServices hostServices;
    private List<LinkObject> pictureLinks = List.of();
    private ListView<LinkObject> pictureLinkListView;
    private String shownLink;
    private int linkIndex = -1;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        webView = new WebView();
        // OpenStreetMap's tile usage policy asks applications to identify themselves.
        webView.getEngine().setUserAgent(webView.getEngine().getUserAgent()
                + " Bahnhofsblick-BW (+https://github.com/hkirn/Bahnhofsblick-BW)");
        URL url = MainController.class.getResource("/startscreen.html");
        webView.getEngine().getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == Worker.State.SUCCEEDED) {
                applyWebTheme();
            }
        });
        webView.getEngine().load(String.valueOf(url));
        pane_pictureView.getChildren().add(webView);
        createPictureNavigation();
        onActionBtnOtherStationPressed();
        applyDatasetTexts();
        btn_back.setDisable(true);
        objectLoader =
                new ObjectLoader(
                        this, this.manager, vboxRight, lbl_hstName);
    }

    @FXML
    protected void onActionBtnLicensePressed() {
        //System.out.println("displayLicence pressed");
        URL url = MainController.class.getResource("/license.html");
        //System.out.println(url);
        webView.getEngine().load(String.valueOf(url));
        shownLink = null;
        linkIndex = -1;
        updatePictureNavigation();
    }

    /** Arrows on the left and right of the picture and a caption with the name of the photo. */
    private void createPictureNavigation() {
        btnPicturePrev = pictureNavButton("‹", "Vorheriges Foto bzw. vorherige Position (←)", -1);
        btnPictureNext = pictureNavButton("›", "Nächstes Foto bzw. nächste Position (→)", +1);
        StackPane.setAlignment(btnPicturePrev, Pos.CENTER_LEFT);
        StackPane.setAlignment(btnPictureNext, Pos.CENTER_RIGHT);
        lblPictureCaption = new Label();
        lblPictureCaption.getStyleClass().add("picture-caption");
        lblPictureCaption.setMouseTransparent(true);
        StackPane.setAlignment(lblPictureCaption, Pos.BOTTOM_CENTER);
        StackPane.setMargin(lblPictureCaption, new Insets(0, 0, 10, 0));
        btnPictureOpen = new Button("Im Browser öffnen ↗");
        btnPictureOpen.getStyleClass().add("picture-open");
        btnPictureOpen.setTooltip(new Tooltip("Foto in voller Größe bzw. Position auf OpenStreetMap im Browser öffnen"));
        btnPictureOpen.setAccessibleText("Foto bzw. Position im Browser öffnen");
        btnPictureOpen.setFocusTraversable(false);
        btnPictureOpen.setOnAction(event -> openShownLinkInBrowser());
        StackPane.setAlignment(btnPictureOpen, Pos.TOP_RIGHT);
        StackPane.setMargin(btnPictureOpen, new Insets(10, 10, 0, 0));
        pane_pictureView.getChildren().addAll(btnPicturePrev, btnPictureNext, lblPictureCaption, btnPictureOpen);
        updatePictureNavigation();
    }

    private Button pictureNavButton(String text, String tooltip, int step) {
        Button button = new Button(text);
        button.getStyleClass().add("picture-nav");
        button.setTooltip(new Tooltip(tooltip));
        // screen readers would only read the arrow character
        button.setAccessibleText(tooltip.replaceAll(" \\(.\\)$", ""));
        button.setFocusTraversable(false);
        button.setOnAction(event -> stepPicture(step));
        StackPane.setMargin(button, new Insets(0, 10, 0, 10));
        return button;
    }

    /** Shows a photo or position (geo link) of the data model in the picture area. */
    void showLink(String link) {
        showLink(link, indexOfLink(link));
    }

    private void showLink(String link, int index) {
        shownLink = link;
        linkIndex = index;
        webView.getEngine().load(ObjectLoader.toWebViewUrl(link));
        updatePictureNavigation();
    }

    /**
     * Sets the photos and positions of the selected object, through which the arrows step. The
     * list view shows them; the one in the picture area is selected there.
     */
    void setLinkSequence(List<LinkObject> links, ListView<LinkObject> listView) {
        pictureLinks = links;
        pictureLinkListView = listView;
        linkIndex = indexOfLink(shownLink);
        if (listView != null) {
            // selecting a row (not only its button) shows the photo as well
            listView.getSelectionModel().selectedIndexProperty().addListener((obs, oldIndex, newIndex) -> {
                int index = newIndex.intValue();
                if (index >= 0 && index != linkIndex && listView == pictureLinkListView) {
                    showLink(pictureLinks.get(index).getLink(), index);
                }
            });
        }
        updatePictureNavigation();
    }

    private int indexOfLink(String link) {
        for (int i = 0; i < pictureLinks.size(); i++) {
            if (pictureLinks.get(i).getLink().equals(link)) {
                return i;
            }
        }
        return -1;
    }

    /** Shows the next (step +1) or previous (step -1) photo or position; wraps around. */
    private void stepPicture(int step) {
        int count = pictureLinks.size();
        if (count == 0) {
            return;
        }
        int index = linkIndex < 0 ? (step > 0 ? 0 : count - 1) : Math.floorMod(linkIndex + step, count);
        showLink(pictureLinks.get(index).getLink(), index);
    }

    private static final KeyCombination SEARCH_KEY =
            new KeyCodeCombination(KeyCode.F, KeyCombination.SHORTCUT_DOWN);

    /**
     * Called by the application once the scene exists. Keyboard shortcuts for the whole window:
     * <ul>
     *   <li>Ctrl+F (Cmd+F on macOS): station search,</li>
     *   <li>Esc: clears the search text in the station list, otherwise "Bahnhof wechseln",</li>
     *   <li>left/right arrow: previous/next photo or position, unless a text field or the map has
     *       the focus (they use the arrows themselves).</li>
     * </ul>
     * Up/down in the object list are handled by the table itself. Ctrl+Plus/Minus/0 change the
     * font size. Also applies the saved settings and starts the update check.
     */
    void attachScene(Scene scene) {
        this.scene = scene;
        applyFontSize();
        menu_darkTheme.setSelected(settings.isDarkTheme());
        menu_checkUpdates.setSelected(settings.isCheckForUpdates());
        if (settings.isCheckForUpdates()) {
            startUpdateCheck();
        }
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            Node focus = scene.getFocusOwner();
            if (event.isShortcutDown() && !event.isAltDown()) {
                KeyCode code = event.getCode();
                if (code == KeyCode.PLUS || code == KeyCode.ADD || code == KeyCode.EQUALS) {
                    changeFontSize(+1);
                    event.consume();
                    return;
                } else if (code == KeyCode.MINUS || code == KeyCode.SUBTRACT) {
                    changeFontSize(-1);
                    event.consume();
                    return;
                } else if (code == KeyCode.DIGIT0 || code == KeyCode.NUMPAD0) {
                    onActionFontReset();
                    event.consume();
                    return;
                }
            }
            boolean inStationList = vboxRight.getChildren().contains(textFieldSearchStationByTown);
            if (SEARCH_KEY.match(event)) {
                if (!inStationList) {
                    btn_otherStation.fire(); // does nothing while disabled (loading)
                }
                if (vboxRight.getChildren().contains(textFieldSearchStationByTown)) {
                    textFieldSearchStationByTown.requestFocus();
                    textFieldSearchStationByTown.selectAll();
                }
                event.consume();
            } else if (event.getCode() == KeyCode.ESCAPE && !event.isShortcutDown()) {
                if (inStationList) {
                    if (!textFieldSearchStationByTown.getText().isEmpty()) {
                        textFieldSearchStationByTown.clear();
                        textFieldSearchStationByTown.requestFocus();
                    }
                } else {
                    btn_otherStation.fire();
                }
                event.consume();
            } else if ((event.getCode() == KeyCode.LEFT || event.getCode() == KeyCode.RIGHT)
                    && !event.isShortcutDown() && !event.isAltDown() && !event.isShiftDown()
                    && !(focus instanceof TextInputControl) && !(focus instanceof WebView)
                    && pictureLinks.size() > 1) {
                stepPicture(event.getCode() == KeyCode.RIGHT ? +1 : -1);
                event.consume();
            }
        });
    }

    /** AtlantaFX theme (light or dark) as saved in the settings; call before the window is shown. */
    static void applyTheme(boolean dark) {
        Application.setUserAgentStylesheet(dark
                ? new PrimerDark().getUserAgentStylesheet()
                : new PrimerLight().getUserAgentStylesheet());
    }

    static boolean isDarkThemeSaved() {
        return new Settings().isDarkTheme();
    }

    @FXML
    protected void onActionDarkTheme() {
        settings.setDarkTheme(menu_darkTheme.isSelected());
        applyTheme(menu_darkTheme.isSelected());
        applyWebTheme();
    }

    /**
     * The HTML pages (start page, licences) follow the theme through the class "dark" on their
     * html element (see page.css); a photo gets a dark background around it.
     */
    private void applyWebTheme() {
        boolean dark = settings.isDarkTheme();
        try {
            webView.getEngine().executeScript("(function(d){var r=d.documentElement;if(!r)return;"
                    + "r.classList.toggle('dark'," + dark + ");"
                    + "if(d.body&&d.contentType&&d.contentType.indexOf('image/')===0)"
                    + "d.body.style.background=" + (dark ? "'#0d1117'" : "''") + ";})(document)");
        } catch (RuntimeException e) {
            // page without script support (e.g. about:blank): nothing to adjust
        }
    }

    @FXML
    protected void onActionFontLarger() {
        changeFontSize(+1);
    }

    @FXML
    protected void onActionFontSmaller() {
        changeFontSize(-1);
    }

    @FXML
    protected void onActionFontReset() {
        settings.setFontSize(Settings.DEFAULT_FONT_SIZE);
        applyFontSize();
    }

    private void changeFontSize(int step) {
        settings.setFontSize(settings.getFontSize() + step);
        applyFontSize();
    }

    /** Base font size of the window (all em sizes follow it) and of the HTML pages. */
    private void applyFontSize() {
        int size = settings.getFontSize();
        if (scene != null) {
            scene.getRoot().setStyle("-fx-font-size: " + size + "px;");
        }
        webView.setFontScale(size / (double) Settings.DEFAULT_FONT_SIZE);
    }

    @FXML
    protected void onActionCheckUpdates() {
        settings.setCheckForUpdates(menu_checkUpdates.isSelected());
    }

    /** Asks GitHub for a newer release in the background; shows a link if there is one. */
    private void startUpdateCheck() {
        Thread thread = new Thread(() -> UpdateCheck.findNewerRelease().ifPresent(release ->
                Platform.runLater(() -> {
                    link_update.setText("Neue Version " + release.version() + " verfügbar");
                    link_update.setUserData(release.url());
                    link_update.setVisible(true);
                    link_update.setManaged(true);
                })), "update-check");
        thread.setDaemon(true);
        thread.start();
    }

    @FXML
    protected void onActionUpdateLink() {
        if (hostServices != null && link_update.getUserData() != null) {
            hostServices.showDocument(link_update.getUserData().toString());
        }
    }

    /** "Auf einen Blick": short overview of the station above its details. */
    void showStationSummary(HaltestelleObject station) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String type : OBJECT_TYPES) {
            counts.put(type, manager.getObjekteList(station.getID(), type).size());
        }
        VBox box = new VBox();
        box.getStyleClass().add("summary-box");
        Label title = new Label("Auf einen Blick");
        title.getStyleClass().add("summary-title");
        box.getChildren().add(title);
        for (String line : StationSummary.lines(manager.getDataset(), station, manager.getHaltesteige(station.getID()),
                manager.getToiletten(station.getID()), counts)) {
            Label label = new Label(line);
            label.setWrapText(true);
            box.getChildren().add(label);
        }
        vboxRight.getChildren().add(box);
    }

    /** Set by the application: opens links in the system's web browser. */
    void setHostServices(HostServices hostServices) {
        this.hostServices = hostServices;
    }

    private void openShownLinkInBrowser() {
        String url = ObjectLoader.toBrowserUrl(shownLink);
        if (url != null && hostServices != null) {
            hostServices.showDocument(url);
        }
    }

    private void updatePictureNavigation() {
        btnPictureOpen.setVisible(ObjectLoader.toBrowserUrl(shownLink) != null);
        // no arrows on the start and licence pages (they are not part of the sequence)
        boolean canStep = pictureLinks.size() > 1 && shownLink != null;
        btnPicturePrev.setVisible(canStep);
        btnPictureNext.setVisible(canStep);
        if (linkIndex >= 0) {
            lblPictureCaption.setText(pictureLinks.get(linkIndex).getBezeichnung()
                    + "  ·  " + (linkIndex + 1) + " / " + pictureLinks.size());
            lblPictureCaption.setVisible(true);
            // what is shown in the picture area, for screen readers
            webView.setAccessibleText(lblPictureCaption.getText().replace("  ·  ", ", ").replace(" / ", " von "));
        } else {
            lblPictureCaption.setVisible(false);
            webView.setAccessibleText("Bildbereich");
        }
        if (pictureLinkListView != null) {
            if (linkIndex >= 0) {
                pictureLinkListView.getSelectionModel().select(linkIndex);
                pictureLinkListView.scrollTo(linkIndex);
            } else {
                pictureLinkListView.getSelectionModel().clearSelection();
            }
        }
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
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
        showFirstObject();
    }

    @FXML
    protected void onActionBtnOtherStationPressed() {
        setAllButtonStateDisable(true);
        if (stationTableView == null) {
            createStationSelection();
        }
        // Reuse the station list built before, so search text, sort order, selection and
        // scroll position are the same as when the user left it.
        updateRecentStationsBar();
        if (recentStationsBar.getChildren().isEmpty()) {
            vboxRight.getChildren().setAll(
                    datasetSwitch, textFieldSearchStationByTown, stationTableView, stationSelectFooter);
        } else {
            vboxRight.getChildren().setAll(datasetSwitch, textFieldSearchStationByTown,
                    recentStationsBar, stationTableView, stationSelectFooter);
        }
        lblDataDate.setText(dataDateText());
        infoObjectTableView = stationTableView;
        if (stationListTopIndex > 0) {
            int topIndex = stationListTopIndex;
            Platform.runLater(() -> stationTableView.scrollTo(topIndex));
        }
        textFieldSearchStationByTown.requestFocus();
    }

    private void createStationSelection() {
        VBox container = new VBox();
        createDatasetSwitch();

        textFieldSearchStationByTown = new TextField();
        textFieldSearchStationByTown.getStyleClass().add("search-field");
        textFieldSearchStationByTown.setTooltip(new Tooltip("Suche (Strg+F), Eingabe löschen (Esc)"));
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

        btnOk = new Button();
        btnOk.getStyleClass().add("accent");
        btnOk.disableProperty().bind(stationTableView.getSelectionModel().selectedItemProperty().isNull());
        btnOk.setOnAction(event -> openSelectedStation());
        hint = new Label();
        hint.getStyleClass().add("status-label");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        lblDataDate = new Label();
        lblDataDate.getStyleClass().add("status-label");
        // the hint may be shortened, the date and the button not
        lblDataDate.setMinWidth(Region.USE_PREF_SIZE);
        btnOk.setMinWidth(Region.USE_PREF_SIZE);
        stationSelectFooter = new HBox(16, hint, lblDataDate, spacer, btnOk);
        stationSelectFooter.setAlignment(Pos.CENTER_LEFT);
    }

    /** Two buttons side by side to switch between the datasets; the current one is selected. */
    private void createDatasetSwitch() {
        ToggleGroup group = new ToggleGroup();
        datasetSwitch = new HBox();
        datasetSwitch.getStyleClass().add("dataset-switch");
        Dataset[] datasets = Dataset.values();
        for (int i = 0; i < datasets.length; i++) {
            Dataset dataset = datasets[i];
            ToggleButton button = new ToggleButton(dataset.label());
            button.setToggleGroup(group);
            button.setMinWidth(Region.USE_PREF_SIZE);
            button.getStyleClass().add(i == 0 ? Styles.LEFT_PILL : Styles.RIGHT_PILL);
            button.setSelected(dataset == manager.getDataset());
            // a selected button stays selected; clicking it again changes nothing
            button.addEventFilter(javafx.scene.input.MouseEvent.MOUSE_RELEASED, event -> {
                if (button.isSelected()) {
                    event.consume();
                }
            });
            button.setOnAction(event -> switchDataset(dataset));
            datasetButtons.put(dataset, button);
            datasetSwitch.getChildren().add(button);
        }
        datasetSwitch.setAccessibleText("Datensatz: Bahnhöfe oder Haltestellen (Bus, Stadtbahn)");
    }

    /**
     * Shows the stations of the other dataset. On first use its station list is loaded in the
     * background (download on the very first time, later from the local copy).
     */
    private void switchDataset(Dataset dataset) {
        datasetButtons.get(dataset).setSelected(true);
        if (dataset == manager.getDataset()) {
            return;
        }
        settings.setDataset(dataset);
        StationManager loaded = managers.get(dataset);
        if (loaded != null) {
            showDataset(loaded);
            return;
        }
        vboxRight.setDisable(true);
        btn_otherStation.setDisable(true);
        showLoading(dataset.label() + " werden geladen …");
        Task<StationManager> loadTask = new Task<>() {
            @Override
            protected StationManager call() {
                return new StationManager(dataset);
            }
        };
        loadTask.setOnSucceeded(event -> {
            hideLoading();
            vboxRight.setDisable(false);
            StationManager result = loadTask.getValue();
            managers.put(dataset, result);
            showDataset(result);
        });
        loadTask.setOnFailed(event -> {
            hideLoading();
            vboxRight.setDisable(false);
            Dataset previous = manager.getDataset();
            datasetButtons.get(previous).setSelected(true);
            settings.setDataset(previous);
            lbl_status.setText("Die Daten konnten nicht geladen werden.");
            loadTask.getException().printStackTrace();
        });
        Thread loader = new Thread(loadTask, "dataset-loader");
        loader.setDaemon(true);
        loader.start();
    }

    /** Puts the station list of the given dataset in place of the current one. */
    private void showDataset(StationManager newManager) {
        manager = newManager;
        objectLoader.setManager(newManager);
        // the shown station belongs to the other dataset: no way back to it
        haltestelleObject = null;
        lbl_hstName.setText("Bitte auswählen");
        lbl_hstPlace.setText("");
        stationListTopIndex = 0;
        stationTableView.setItems(manager.getHaltestelleList(textFieldSearchStationByTown.getText()));
        stationTableView.sort();
        applyDatasetTexts();
        onActionBtnOtherStationPressed();
        btn_back.setDisable(true);
        lbl_status.setText("");
    }

    /** Texts that name the kind of station: "Bahnhof" or "Haltestelle", "Bahnsteige" or "Steige". */
    private void applyDatasetTexts() {
        Dataset dataset = manager.getDataset();
        boolean stations = dataset == Dataset.BAHNHOEFE;
        String station = dataset.station();
        lbl_stationCaption.setText(station);
        lbl_equipment.setText(stations ? "Ausstattung des Bahnhofs" : "Ausstattung der Haltestelle");
        lbl_platformGroup.setText(dataset.platform() + " und Wege");
        btn_displayHaltesteig.getProperties().put("baseText", dataset.platforms());
        btn_displayHaltesteig.setText(dataset.platforms());
        btn_otherStation.setText(station + " wechseln");
        btn_otherStation.getTooltip().setText(
                (stations ? "Anderen Bahnhof" : "Andere Haltestelle") + " suchen (Esc oder Strg+F)");
        btn_back.setText(stations ? "Zurück zum Bahnhof" : "Zurück zur Haltestelle");
        if (textFieldSearchStationByTown != null) {
            textFieldSearchStationByTown.setPromptText(stations
                    ? "Ort, Bahnhof oder Landkreis suchen, z. B. Stuttgart oder Schwabstraße"
                    : "Ort, Haltestelle oder Landkreis suchen, z. B. Lauffen Postplatz");
            textFieldSearchStationByTown.setAccessibleText(
                    (stations ? "Bahnhofssuche" : "Haltestellensuche") + ": Ort, " + station + " oder Landkreis");
            btnOk.setText(station + " anzeigen");
            hint.setText("Doppelklick öffnet " + (stations ? "den Bahnhof" : "die Haltestelle"));
            stationTableView.setPlaceholder(new Label(stations ? "Kein Bahnhof gefunden" : "Keine Haltestelle gefunden"));
            datasetButtons.forEach((d, button) -> button.setSelected(d == dataset));
        }
    }

    /** Buttons for the recently opened stations (newest first); empty if there are none. */
    private void updateRecentStationsBar() {
        if (recentStationsBar == null) {
            recentStationsBar = new HBox(6);
            recentStationsBar.setAlignment(Pos.CENTER_LEFT);
            recentStationsBar.getStyleClass().add("recent-bar");
        }
        recentStationsBar.getChildren().clear();
        for (String id : settings.getRecentStations(manager.getDataset())) {
            HaltestelleObject station;
            try {
                station = manager.searchById(id);
            } catch (java.util.NoSuchElementException e) {
                settings.removeRecentStation(manager.getDataset(), id); // no longer in the dataset
                continue;
            }
            Button button = new Button(station.getHST_Name());
            button.getStyleClass().add("small");
            button.setMinWidth(0);
            button.setTooltip(new Tooltip(station.getHST_Name() + "  ·  " + placeOf(station)));
            button.setAccessibleText("Zuletzt geöffnet: " + station.getHST_Name());
            button.setOnAction(event -> {
                stationListTopIndex = firstVisibleStationIndex();
                openStation(station);
            });
            recentStationsBar.getChildren().add(button);
        }
        if (!recentStationsBar.getChildren().isEmpty()) {
            Label label = new Label("Zuletzt:");
            label.getStyleClass().add("status-label");
            label.setMinWidth(Region.USE_PREF_SIZE);
            recentStationsBar.getChildren().add(0, label);
        }
    }

    /** Town and district of a station, e.g. "Lauffen (Neckar) · Heilbronn"; empty if unknown. */
    static String placeOf(HaltestelleObject station) {
        return Stream.of(station.getTown(), station.getDistrict())
                .filter(part -> part != null && !part.isBlank())
                .distinct()
                .collect(Collectors.joining("  ·  "));
    }

    /**
     * "Datenstand NVBW: 18.09.2026", or "Offline – gespeicherte Daten vom …" without network;
     * empty if the date is unknown.
     */
    private String dataDateText() {
        Instant lastModified = manager.getDataLastModified();
        if (lastModified == null) {
            return manager.isOffline() ? "Offline – gespeicherte Daten" : "";
        }
        String date = DateTimeFormatter.ofPattern("dd.MM.yyyy")
                .format(lastModified.atZone(ZoneId.systemDefault()));
        return manager.isOffline()
                ? "Offline – gespeicherte Daten vom " + date
                : "Datenstand NVBW: " + date;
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
        lbl_hstPlace.setText(placeOf(station));
        settings.addRecentStation(manager.getDataset(), station.getID());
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

    /**
     * Selects the first object of the list that an object type button opened; selecting shows it.
     * The list gets the focus, so the arrow keys step through the objects right away.
     */
    private void showFirstObject() {
        if (!infoObjectTableView.getItems().isEmpty()) {
            infoObjectTableView.getSelectionModel().select(0);
            infoObjectTableView.requestFocus();
        }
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
        for (Button button : createButtonList()) {
            button.setDisable(true);
        }
        if (state) {
            // no station shown: plain labels without the counts of the previous station
            objectTypeButtons().forEach((type, button) -> button.setText(baseText(button)));
        } else {
            checkObjectListAndActivateButtons();
            lbl_status.setText("");
        }
    }

    /** The object type buttons, keyed by the object type of StationManager.getObjekteList. */
    private Map<String, Button> objectTypeButtons() {
        Map<String, Button> buttons = new LinkedHashMap<>();
        buttons.put("Haltesteig", btn_displayHaltesteig);
        buttons.put("Aufzug", btn_displayAufzug);
        buttons.put("Engstelle", btn_displayEngstelle);
        buttons.put("Fahrkartenautomat", btn_displayFahrkartenautomat);
        buttons.put("Fahrradanlage", btn_displayFahrradanlage);
        buttons.put("Gleisquerung", btn_displayGleisquerung);
        buttons.put("Informationsstelle", btn_displayInformationsstelle);
        buttons.put("Leihradanlage", btn_displayLeihradanlage);
        buttons.put("Parkplatz", btn_displayParkplatz);
        buttons.put("Rampe", btn_displayRampe);
        buttons.put("Rolltreppe", btn_displayRolltreppe);
        buttons.put("Stationsplan", btn_displayStationsplan);
        buttons.put("Taxi", btn_displayTaxi);
        buttons.put("Toilette", btn_displayToilette);
        buttons.put("Treppe", btn_displayTreppe);
        buttons.put("Tuer", btn_displayTuer);
        buttons.put("Verkaufsstelle", btn_displayVerkaufsstelle);
        buttons.put("Weg", btn_displayWeg);
        return buttons;
    }

    /** The label from the FXML, without a count; remembered on first use. */
    private static String baseText(Button button) {
        return (String) button.getProperties().computeIfAbsent("baseText", key -> button.getText());
    }

    /**
     * Shows how many objects of each type the station has, e.g. "Aufzug (3)", and enables the
     * buttons of the types that exist. "Bahnsteige" stays enabled, it also shows the station.
     */
    private void checkObjectListAndActivateButtons() {
        objectTypeButtons().forEach((type, button) -> {
            int count = manager.getObjekteList(haltestelleObject.getID(), type).size();
            button.setText(count > 0 ? baseText(button) + " (" + count + ")" : baseText(button));
            button.setAccessibleText(baseText(button) + ", "
                    + (count == 1 ? "1 Eintrag" : (count == 0 ? "keine" : count) + " Einträge"));
            button.setDisable(count == 0 && !type.equals("Haltesteig"));
        });
        btn_otherStation.setDisable(false);
        btn_back.setDisable(false);
    }
}
