package io.github.hkirn.bahnhofsblick.ui;

import io.github.hkirn.bahnhofsblick.data.ValueLabels;
import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.util.List;

public class TableViewCreator {
    private final MainController controller;

    public TableViewCreator(MainController controller) {
        this.controller = controller;
    }

    /**
     * Station list for the selection. The id (infoType) is not shown, it is only used to look up
     * the selected station.
     */
    protected TableView<InfoObject> createStationSelectInfoTableView(
            ObservableList<InfoObject> listToShow, VBox positionToDisplay) {
        TableColumn<InfoObject, String> townColumn = column("Ort", "extra2");
        TableColumn<InfoObject, String> nameColumn = column("Name", "info");
        TableColumn<InfoObject, String> districtColumn = column("Landkreis", "extra1");
        TableColumn<InfoObject, String> photoColumn = column("Fotos", "extra3");

        TableView<InfoObject> infoObjectTableView = new TableView<>(listToShow);
        infoObjectTableView.getColumns().addAll(townColumn, nameColumn, districtColumn, photoColumn);
        infoObjectTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        infoObjectTableView.setPlaceholder(new Label("Kein Bahnhof gefunden"));
        // relative column widths: Ort 25 %, Name 42 %, Landkreis 23 %, Fotos 10 %
        townColumn.setMaxWidth(1f * Integer.MAX_VALUE * 25);
        nameColumn.setMaxWidth(1f * Integer.MAX_VALUE * 42);
        districtColumn.setMaxWidth(1f * Integer.MAX_VALUE * 23);
        photoColumn.setMaxWidth(1f * Integer.MAX_VALUE * 10);
        // a check mark instead of "Ja"/"Nein"; sorting still uses the text
        photoColumn.setCellFactory(column -> new TableCell<>() {
            {
                getStyleClass().add("photo-check");
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                boolean photos = !empty && "Ja".equals(item);
                setText(photos ? "✓" : null);
                setAccessibleText(empty ? null : (photos ? "Fotos vorhanden" : "keine Fotos"));
            }
        });
        // Some stations have no town in the dataset: list them after the others
        townColumn.setComparator((a, b) -> {
            boolean aEmpty = a == null || a.isBlank();
            boolean bEmpty = b == null || b.isBlank();
            if (aEmpty || bEmpty) {
                return Boolean.compare(aEmpty, bEmpty);
            }
            return a.compareToIgnoreCase(b);
        });
        townColumn.setSortType(TableColumn.SortType.ASCENDING);
        infoObjectTableView.getSortOrder().add(townColumn);
        infoObjectTableView.sort();

        VBox.setVgrow(infoObjectTableView, Priority.ALWAYS);
        positionToDisplay.getChildren().add(infoObjectTableView);
        return infoObjectTableView;
    }

    private static TableColumn<InfoObject, String> column(String title, String property) {
        TableColumn<InfoObject, String> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        return column;
    }

    protected TableView<InfoObject> createClickableObjectInfoTableView(
            ObservableList<InfoObject> listToShow, int hight, VBox positionToDisplay) {
        String description1stColumn = "Objekt-Id";
        String description2ndColumn = "Bezeichnung";
        String name1stColumn = "infoType";
        TableView<InfoObject> infoObjectTableView;

        TableColumn<InfoObject, String> infoTypeColumn = new TableColumn<>(description1stColumn);
        infoTypeColumn.setCellValueFactory(new PropertyValueFactory<>(name1stColumn));

        TableColumn<InfoObject, String> infoColumn = new TableColumn<>(description2ndColumn);
        // coded values of the dataset (e.g. Anlagentyp of a Fahrradanlage) as readable text
        infoColumn.setCellValueFactory(
                cell -> new SimpleStringProperty(ValueLabels.display(cell.getValue().getInfo())));

        infoObjectTableView = new TableView<>();
        infoObjectTableView.setPrefHeight(hight);
        infoObjectTableView.setMinHeight(120);
        infoObjectTableView.setItems(listToShow);
        infoObjectTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        infoColumn.setCellFactory(column -> new WrappingCell());

        // numbers in ids and names by value: TREPPE-2 before TREPPE-10, Steig 2 before Steig 10
        infoTypeColumn.setComparator(TableViewCreator::naturalCompare);
        infoColumn.setComparator(TableViewCreator::naturalCompare);

        infoObjectTableView.getColumns().addAll(infoTypeColumn, infoColumn);
        infoObjectTableView.getSortOrder().add(infoTypeColumn);
        infoObjectTableView.sort();

        // show the object as soon as it is selected, by mouse or with the arrow keys
        infoObjectTableView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldItem, newItem) -> {
                    if (newItem != null) {
                        controller.loadObject();
                    }
                });

        positionToDisplay.getChildren().add(infoObjectTableView);
        return infoObjectTableView;
    }

    protected TableView<InfoObject> createInfoObjectInfoTableView(
            ObservableList<InfoObject> listToShow, int hight, VBox positionToDisplay) {
        String description1stColumn = "Art der Information";
        String description2ndColumn = "Information";
        String name1stColumn = "infoType";
        String name2ndColumn = "info";
        TableView<InfoObject> infoObjectTableView;

        TableColumn<InfoObject, String> infoTypeColumn = new TableColumn<>(description1stColumn);
        infoTypeColumn.setCellValueFactory(new PropertyValueFactory<>(name1stColumn));

        TableColumn<InfoObject, String> infoColumn = new TableColumn<>(description2ndColumn);
        infoColumn.setCellValueFactory(new PropertyValueFactory<>(name2ndColumn));

        infoObjectTableView = new TableView<>();
        infoObjectTableView.setPrefHeight(hight);
        infoObjectTableView.setMinHeight(150);
        infoObjectTableView.setItems(createListWithoutEmptyLines(listToShow));
        infoObjectTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        infoObjectTableView.setPlaceholder(new Label("Bitte einen Eintrag auswählen"));
        infoTypeColumn.setMaxWidth(1f * Integer.MAX_VALUE * 40);
        infoColumn.setMaxWidth(1f * Integer.MAX_VALUE * 60);

        // Long texts wrap onto several lines instead of being cut off with "..."
        infoTypeColumn.setCellFactory(column -> new WrappingCell());
        infoColumn.setCellFactory(column -> new WrappingCell());

        infoObjectTableView.getColumns().addAll(infoTypeColumn, infoColumn);
        VBox.setVgrow(infoObjectTableView, Priority.ALWAYS);
        positionToDisplay.getChildren().add(infoObjectTableView);
        return infoObjectTableView;
    }

    /**
     * Table cell that wraps its text to the column width; the row grows with it. A Text node is
     * used because a wrapping TableCell alone does not get taller.
     */
    static class WrappingCell extends TableCell<InfoObject, String> {
        private final Text text = new Text();

        WrappingCell() {
            text.wrappingWidthProperty().bind(widthProperty().subtract(
                    Bindings.createDoubleBinding(() -> snappedLeftInset() + snappedRightInset() + 2,
                            paddingProperty())));
            // follow the cell's text color, e.g. on a selected row
            text.fillProperty().bind(textFillProperty());
            text.fontProperty().bind(fontProperty());
            setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
            setPrefHeight(Control.USE_COMPUTED_SIZE);
        }

        @Override
        protected void updateItem(String item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                text.setText(null);
                setGraphic(null);
            } else {
                text.setText(item);
                setGraphic(text);
            }
        }
    }

    class LinkCell extends ListCell<LinkObject> {
        private final MainController controller;

        public LinkCell(final MainController haltestelleController) {
            this.controller = haltestelleController;
        }

        @Override
        public void updateItem(LinkObject item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setText(null);
                setGraphic(null);
            } else {
                Button showButton = new Button("Anzeigen");
                showButton.getStyleClass().add("small");
                showButton.setOnAction((event) -> onActionShow(item, controller));
                showButton.setAccessibleText(item.getBezeichnung() + " anzeigen");
                setText(item.getBezeichnung());
                setGraphic(showButton);
            }
        }
    }

    private void onActionShow(LinkObject item, MainController controller) {
        controller.showLink(item.getLink());
    }

    protected void createLinkListView(
            ObservableList<LinkObject> linkObjects, VBox positionToDisplay) {
        if (linkObjects == null) {
            controller.setLinkSequence(List.of(), null); // nothing selected yet
            return;
        }
        // Only photos and positions that exist; missing ones are not listed
        ObservableList<LinkObject> available = FXCollections.observableArrayList();
        for (LinkObject linkObject : linkObjects) {
            if (linkObject.getLink() != null) {
                available.add(linkObject);
            }
        }
        Label caption = new Label(available.isEmpty()
                ? "Keine Fotos oder Position vorhanden"
                : "Fotos und Position");
        caption.getStyleClass().add("section-label");
        ListView<LinkObject> linkListView = new ListView<>(available);
        linkListView.getStyleClass().add("link-list");
        linkListView.setCellFactory(list -> new LinkCell(controller));
        linkListView.setPrefHeight(Math.min(available.size(), 6) * 40 + 4);
        linkListView.setMinHeight(available.isEmpty() ? 0 : 84);
        positionToDisplay.getChildren().add(caption);
        if (!available.isEmpty()) {
            positionToDisplay.getChildren().add(linkListView);
        }
        // the arrows on the picture step through these links
        controller.setLinkSequence(available, linkListView);
    }

    private ObservableList<InfoObject> createListWithoutEmptyLines(ObservableList<InfoObject> list2Convert) {
        ObservableList<InfoObject> listToReturn = FXCollections.observableArrayList();
        if (list2Convert == null) {
            return null;
        }
        for (InfoObject infoObject : list2Convert) {
            // empty values and 0 (missing numbers) are not shown
            if (!ValueLabels.isMissing(infoObject.getInfo())) {
                // coded values of the dataset (e.g. "keine_Beleuchtung") as readable text,
                // numbers in German format
                listToReturn.add(new InfoObject(infoObject.getInfoType(), ValueLabels.display(infoObject.getInfo())));
            }
        }
        return listToReturn;
    }

    /** Compares texts case-insensitively, but runs of digits by their numeric value. */
    static int naturalCompare(String a, String b) {
        if (a == null || b == null) {
            return a == null ? (b == null ? 0 : -1) : 1;
        }
        int i = 0;
        int j = 0;
        while (i < a.length() && j < b.length()) {
            char ca = a.charAt(i);
            char cb = b.charAt(j);
            if (Character.isDigit(ca) && Character.isDigit(cb)) {
                int startA = i;
                int startB = j;
                while (i < a.length() && Character.isDigit(a.charAt(i))) {
                    i++;
                }
                while (j < b.length() && Character.isDigit(b.charAt(j))) {
                    j++;
                }
                String numA = a.substring(startA, i).replaceFirst("^0+(?=.)", "");
                String numB = b.substring(startB, j).replaceFirst("^0+(?=.)", "");
                int result = numA.length() != numB.length()
                        ? Integer.compare(numA.length(), numB.length())
                        : numA.compareTo(numB);
                if (result != 0) {
                    return result;
                }
            } else {
                int result = Character.compare(Character.toLowerCase(ca), Character.toLowerCase(cb));
                if (result != 0) {
                    return result;
                }
                i++;
                j++;
            }
        }
        return Integer.compare(a.length() - i, b.length() - j);
    }
}
