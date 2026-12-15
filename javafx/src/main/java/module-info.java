module at.htlleonding.registry {
    requires javafx.controls;
    requires javafx.fxml;

    opens at.htlleonding.registry to javafx.fxml;        // FXMLLoader injects via reflection

    exports at.htlleonding.registry;
}
