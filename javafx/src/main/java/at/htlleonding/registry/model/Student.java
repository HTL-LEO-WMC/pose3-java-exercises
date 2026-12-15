package at.htlleonding.registry.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/** A student with JavaFX properties, so TableView columns and bindings can observe it. */
public class Student {

    private final StringProperty mName = new SimpleStringProperty(this, "name", "");
    private final StringProperty mEmail = new SimpleStringProperty(this, "email", "");
    private final StringProperty mSchoolClass = new SimpleStringProperty(this, "schoolClass", "");

    public Student(String name, String email, String schoolClass) {
        mName.set(name);
        mEmail.set(email);
        mSchoolClass.set(schoolClass);
    }

    public String getName() { return mName.get(); }
    public void setName(String name) { mName.set(name); }
    public StringProperty nameProperty() { return mName; }      // the accessor binding needs

    public String getEmail() { return mEmail.get(); }
    public void setEmail(String email) { mEmail.set(email); }
    public StringProperty emailProperty() { return mEmail; }

    public String getSchoolClass() { return mSchoolClass.get(); }
    public void setSchoolClass(String schoolClass) { mSchoolClass.set(schoolClass); }
    public StringProperty schoolClassProperty() { return mSchoolClass; }

    @Override
    public String toString() {
        return getName() + " (" + getSchoolClass() + ")";
    }
}
