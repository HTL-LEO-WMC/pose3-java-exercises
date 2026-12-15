package at.htlleonding.registry.mvc;

import at.htlleonding.registry.model.Student;
import at.htlleonding.registry.model.StudentRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

/** MVC: the controller pulls from and pushes into the controls by hand. */
public class RegistryController {

    @FXML private TextField nameField;          // injected by FXMLLoader, by fx:id
    @FXML private TextField emailField;
    @FXML private ComboBox<String> classBox;
    @FXML private ListView<Student> studentList;
    @FXML private Label statusLabel;

    private final StudentRepository mRepository = new StudentRepository();

    @FXML
    private void initialize() {                 // called after injection
        classBox.setItems(FXCollections.observableArrayList("3AHIF", "4AHIF", "5AHIF"));
        statusLabel.setText("");
    }

    @FXML
    private void onAdd() {                      // named in onAction="#onAdd"
        if (nameField.getText().isBlank() || emailField.getText().isBlank() || classBox.getValue() == null) {
            statusLabel.setText("Name, e-mail and class are required");
            return;
        }
        Student student = new Student(nameField.getText(), emailField.getText(), classBox.getValue());
        mRepository.save(student);
        studentList.getItems().add(student);
        statusLabel.setText("Added " + student.getName());
        nameField.clear();
        emailField.clear();
    }
}
