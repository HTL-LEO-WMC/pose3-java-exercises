package at.htlleonding.io;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Notebook implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String mName;
    private final List<Note> mNotes = new ArrayList<>();

    public Notebook(String name) {
        mName = name;
    }

    public void add(Note note) {
        mNotes.add(note);
    }

    public List<Note> getNotes() {
        return mNotes;
    }

    @Override
    public String toString() {
        return "Notebook " + mName + " with " + mNotes.size() + " notes";
    }
}
