package at.htlleonding.registry.mvvm;

import at.htlleonding.registry.model.Student;
import at.htlleonding.registry.model.StudentRepository;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/** MVVM: the state of the screen as properties, the command as a method, no controls anywhere. */
public class RegistryViewModel {

    private final StringProperty mName = new SimpleStringProperty("");
    private final StringProperty mEmail = new SimpleStringProperty("");
    private final ObjectProperty<String> mSchoolClass = new SimpleObjectProperty<>();
    private final StringProperty mStatus = new SimpleStringProperty("");
    private final ObservableList<String> mClasses = FXCollections.observableArrayList("3AHIF", "4AHIF", "5AHIF");
    private final ObservableList<Student> mStudents = FXCollections.observableArrayList();
    private final BooleanBinding mAddDisabled = mName.isEmpty().or(mEmail.isEmpty()).or(mSchoolClass.isNull());

    private final StudentRepository mRepository;

    public RegistryViewModel(StudentRepository repository) {
        mRepository = repository;
        mStudents.addAll(repository.findAll());
    }

    /** The command: screen to model. */
    public void add() {
        Student student = new Student(mName.get(), mEmail.get(), mSchoolClass.get());
        mRepository.save(student);
        mStudents.add(student);
        mStatus.set("Added " + student.getName());
        mName.set("");
        mEmail.set("");
    }

    public StringProperty nameProperty() { return mName; }
    public StringProperty emailProperty() { return mEmail; }
    public ObjectProperty<String> schoolClassProperty() { return mSchoolClass; }
    public ReadOnlyStringProperty statusProperty() { return mStatus; }
    public BooleanBinding addDisabledProperty() { return mAddDisabled; }
    public ObservableList<String> getClasses() { return mClasses; }
    public ObservableList<Student> getStudents() { return mStudents; }
}
