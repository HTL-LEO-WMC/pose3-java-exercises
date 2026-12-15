package at.htlleonding.registry.mvvm;

import at.htlleonding.registry.model.Student;
import at.htlleonding.registry.model.StudentRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

/** MVVM: thin. Binds controls to the view model, delegates the command, nothing else. */
public class RegistryMvvmController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private ComboBox<String> classBox;
    @FXML private Button addButton;
    @FXML private ListView<Student> studentList;
    @FXML private Label statusLabel;

    private final RegistryViewModel mViewModel = new RegistryViewModel(new StudentRepository());

    @FXML
    private void initialize() {
        nameField.textProperty().bindBidirectional(mViewModel.nameProperty());
        emailField.textProperty().bindBidirectional(mViewModel.emailProperty());
        classBox.setItems(mViewModel.getClasses());
        classBox.valueProperty().bindBidirectional(mViewModel.schoolClassProperty());
        addButton.disableProperty().bind(mViewModel.addDisabledProperty());
        studentList.setItems(mViewModel.getStudents());
        statusLabel.textProperty().bind(mViewModel.statusProperty());
    }

    @FXML
    private void onAdd() {
        mViewModel.add();
    }
}
