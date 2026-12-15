package at.htlleonding.registry;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/** One tab per layout container, so the class can see them side by side. */
public final class LayoutGallery {

    private LayoutGallery() { }

    public static Parent build() {
        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        tabs.getTabs().add(new Tab("StackPane", stackPane()));
        tabs.getTabs().add(new Tab("AnchorPane", anchorPane()));
        tabs.getTabs().add(new Tab("HBox", hBox()));
        tabs.getTabs().add(new Tab("VBox", vBox()));
        tabs.getTabs().add(new Tab("FlowPane", flowPane()));
        tabs.getTabs().add(new Tab("TilePane", tilePane()));
        tabs.getTabs().add(new Tab("GridPane", gridPane()));
        tabs.getTabs().add(new Tab("BorderPane", borderPane()));
        return tabs;
    }

    static Parent stackPane() {
        Rectangle background = new Rectangle(300, 150, Color.LIGHTSTEELBLUE);
        Label text = new Label("children stack on top of each other");
        return new StackPane(background, text);            // centred by default
    }

    static Parent anchorPane() {
        AnchorPane pane = new AnchorPane();
        Button topLeft = new Button("top left");
        Button bottomRight = new Button("bottom right");
        AnchorPane.setTopAnchor(topLeft, 10.0);            // static setters store constraints
        AnchorPane.setLeftAnchor(topLeft, 10.0);
        AnchorPane.setBottomAnchor(bottomRight, 10.0);
        AnchorPane.setRightAnchor(bottomRight, 10.0);
        pane.getChildren().addAll(topLeft, bottomRight);
        return pane;
    }

    static Parent hBox() {
        HBox box = new HBox(10, new Button("one"), new Button("two"), new Button("three"));
        box.setPadding(new Insets(10));
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    static Parent vBox() {
        VBox box = new VBox(10, new Label("Name"), new Label("E-Mail"), new Label("Class"));
        box.setPadding(new Insets(10));
        return box;
    }

    static Parent flowPane() {
        FlowPane flow = new FlowPane(5, 5);                // wraps when the row is full
        for (int i = 1; i <= 12; i++) {
            flow.getChildren().add(new Button("tag " + i));
        }
        return flow;
    }

    static Parent tilePane() {
        TilePane tiles = new TilePane(5, 5);               // every cell the same size
        for (int i = 1; i <= 8; i++) {
            tiles.getChildren().add(new Button("tile " + i));
        }
        return tiles;
    }

    static Parent gridPane() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));
        grid.add(new Label("Name:"), 0, 0);                // column, row
        grid.add(new Label("Ada Lovelace"), 1, 0);
        grid.add(new Label("E-Mail:"), 0, 1);
        grid.add(new Label("ada@example.org"), 1, 1);
        grid.add(new Button("Save"), 1, 2);
        return grid;
    }

    static Parent borderPane() {
        BorderPane border = new BorderPane();
        border.setTop(new Label("top: menu or toolbar"));
        border.setLeft(new Label("left: navigation"));
        border.setCenter(new Label("center: the content grows"));
        border.setRight(new Label("right: details"));
        border.setBottom(new Label("bottom: status"));
        return border;
    }
}
