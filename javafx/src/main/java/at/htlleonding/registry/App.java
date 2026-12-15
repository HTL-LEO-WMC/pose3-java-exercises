package at.htlleonding.registry;

import at.htlleonding.registry.model.StudentRepository;
import at.htlleonding.registry.view.RegistryPane;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private StudentRepository mRepository;

    @Override
    public void init() {
        System.out.println("init  on " + Thread.currentThread().getName());
        mRepository = new StudentRepository();          // model, no UI here
    }

    @Override
    public void start(Stage primaryStage) {
        System.out.println("start on " + Thread.currentThread().getName());

        Label title = new Label("Student Registry");
        title.setId("title");

        Button layouts = new Button("Layout gallery");
        layouts.setOnAction(e -> open("Layout gallery", LayoutGallery.build(), 600, 400));

        Button registry = new Button("Registry (code)");
        registry.setOnAction(e -> open("Registry (code)", new RegistryPane(mRepository), 700, 450));

        Button mvc = new Button("Registry (FXML + MVC)");
        mvc.setOnAction(e -> open("Registry (MVC)", loadFxml("mvc/registry-mvc.fxml"), 500, 350));

        Button mvvm = new Button("Registry (FXML + MVVM)");
        mvvm.setOnAction(e -> open("Registry (MVVM)", loadFxml("mvvm/registry-mvvm.fxml"), 500, 350));

        VBox root = new VBox(10, title, layouts, registry, mvc, mvvm);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 400, 300);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        primaryStage.setTitle("Student Registry");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @Override
    public void stop() {
        System.out.println("stop  on " + Thread.currentThread().getName());
    }

    private void open(String title, Parent root, int width, int height) {
        Stage stage = new Stage();
        Scene scene = new Scene(root, width, height);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }

    private Parent loadFxml(String resource) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(resource));
            return loader.load();                      // creates the controller, injects, calls initialize
        } catch (IOException e) {
            throw new IllegalStateException("cannot load " + resource, e);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
