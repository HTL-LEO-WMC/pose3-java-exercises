module at.htlleonding.registry {
    requires javafx.controls;
    requires javafx.fxml;

    opens at.htlleonding.registry to javafx.fxml;        // FXMLLoader injects via reflection
    opens at.htlleonding.registry.mvc to javafx.fxml;
    opens at.htlleonding.registry.mvvm to javafx.fxml;

    exports at.htlleonding.registry;
    exports at.htlleonding.registry.model;
    exports at.htlleonding.registry.mvvm;
}
