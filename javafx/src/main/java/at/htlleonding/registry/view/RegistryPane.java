package at.htlleonding.registry.view;

import at.htlleonding.registry.model.Student;
import at.htlleonding.registry.model.StudentRepository;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

/** The registry built in code: controls, events, properties, bindings, a background Task. */
public class RegistryPane extends BorderPane {

    private final StudentRepository mRepository;
    private final ObservableList<Student> mStudents = FXCollections.observableArrayList();
    private final ObservableList<String> mLog = FXCollections.observableArrayList();

    private final TextField mNameField = new TextField();
    private final TextField mEmailField = new TextField();
    private final ComboBox<String> mClassBox = new ComboBox<>(
            FXCollections.observableArrayList("3AHIF", "4AHIF", "5AHIF"));
    private final Button mAddButton = new Button("Add");
    private final Button mImportButton = new Button("Import demo data");
    private final Label mPreviewLabel = new Label();
    private final Label mCountLabel = new Label();
    private final ProgressBar mProgress = new ProgressBar(0);
    private final Label mStatusLabel = new Label("ready");
    private final TableView<Student> mTable = new TableView<>(mStudents);
    private final ListView<String> mLogView = new ListView<>(mLog);

    public RegistryPane(StudentRepository repository) {
        mRepository = repository;
        setPadding(new Insets(10));
        setTop(buildForm());
        setCenter(buildTable());
        setRight(mLogView);
        setBottom(buildStatusBar());
        wireEvents();
        wireBindings();
    }

    private GridPane buildForm() {
        mNameField.setPromptText("Name");
        mEmailField.setPromptText("E-Mail");
        mClassBox.setPromptText("Class");
        mNameField.setId("nameField");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(5);
        form.add(new Label("Name:"), 0, 0);
        form.add(mNameField, 1, 0);
        form.add(new Label("E-Mail:"), 0, 1);
        form.add(mEmailField, 1, 1);
        form.add(new Label("Class:"), 0, 2);
        form.add(mClassBox, 1, 2);
        form.add(new HBox(10, mAddButton, mImportButton), 1, 3);
        form.add(mPreviewLabel, 0, 4, 2, 1);
        return form;
    }

    private TableView<Student> buildTable() {
        TableColumn<Student, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(cell -> cell.getValue().nameProperty());
        TableColumn<Student, String> emailCol = new TableColumn<>("E-Mail");
        emailCol.setCellValueFactory(cell -> cell.getValue().emailProperty());
        TableColumn<Student, String> classCol = new TableColumn<>("Class");
        classCol.setCellValueFactory(cell -> cell.getValue().schoolClassProperty());
        mTable.getColumns().addAll(nameCol, emailCol, classCol);
        mTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        mLogView.setPrefWidth(220);
        return mTable;
    }

    private VBox buildStatusBar() {
        mProgress.setMaxWidth(Double.MAX_VALUE);
        return new VBox(5, mProgress, new HBox(20, mCountLabel, mStatusLabel));
    }

    private void wireEvents() {
        mAddButton.setOnAction(e -> addStudent());                       // EventHandler<ActionEvent>
        mEmailField.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) {
                addStudent();
            }
        });
        mImportButton.setOnAction(e -> importWithTask());

        // bubbling: a click on any child reaches the pane, unless a handler consumes it
        setOnMouseClicked(e -> log("pane saw a click at " + (int) e.getX() + "," + (int) e.getY()));
        mLogView.setOnMouseClicked(e -> e.consume());                   // stops here
    }

    private void wireBindings() {
        // computed binding: the button is disabled until the form is complete
        mAddButton.disableProperty().bind(mNameField.textProperty().isEmpty()
                .or(mEmailField.textProperty().isEmpty())
                .or(mClassBox.valueProperty().isNull()));

        // unidirectional binding with an expression
        mPreviewLabel.textProperty().bind(mNameField.textProperty()
                .concat(" <").concat(mEmailField.textProperty()).concat(">"));

        // Bindings helper over an observable list
        mCountLabel.textProperty().bind(Bindings.createStringBinding(
                () -> mStudents.size() + " students", mStudents));

        // ChangeListener: old and new value
        mNameField.textProperty().addListener((obs, oldValue, newValue) ->
                System.out.println("name: '" + oldValue + "' -> '" + newValue + "'"));

        // ListChangeListener on the observable list
        mStudents.addListener((ListChangeListener<Student>) change -> {
            while (change.next()) {
                if (change.wasAdded()) {
                    log("added " + change.getAddedSubList());
                }
            }
        });
    }

    private void addStudent() {
        Student student = new Student(mNameField.getText(), mEmailField.getText(), mClassBox.getValue());
        mRepository.save(student);
        mStudents.add(student);
        mNameField.clear();
        mEmailField.clear();
        mNameField.requestFocus();
    }

    /** Step 6, first attempt: freezes the window. Kept for the demo, not wired to a button. */
    void importOnFxThread() {
        try {
            mRepository.importDemoData((done, total) -> mProgress.setProgress((double) done / total));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Step 6, second attempt: a plain thread. Touching a node from it throws IllegalStateException. */
    void importOnPlainThread() {
        Thread.ofVirtual().start(() -> {
            try {
                List<Student> imported = mRepository.importDemoData((done, total) ->
                        Platform.runLater(() -> mProgress.setProgress((double) done / total)));
                Platform.runLater(() -> mStudents.addAll(imported));    // back to the FX thread
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    /** Step 6, the proper way: a Task, progress and message bound, result delivered on the FX thread. */
    private void importWithTask() {
        Task<List<Student>> importTask = new Task<>() {
            @Override
            protected List<Student> call() throws Exception {       // worker thread
                updateMessage("importing ...");
                List<Student> imported = mRepository.importDemoData(this::updateProgress);
                updateMessage("imported " + imported.size());
                return imported;
            }
        };
        mProgress.progressProperty().bind(importTask.progressProperty());
        mStatusLabel.textProperty().bind(importTask.messageProperty());
        mImportButton.disableProperty().bind(importTask.runningProperty());
        importTask.setOnSucceeded(e -> mStudents.addAll(importTask.getValue()));   // FX thread
        importTask.setOnFailed(e -> log("import failed: " + importTask.getException()));

        Thread.ofVirtual().name("import").start(importTask);
    }

    private void log(String message) {
        mLog.add(message);
    }
}
