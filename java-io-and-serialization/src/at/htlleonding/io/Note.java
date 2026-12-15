package at.htlleonding.io;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Note extends Entity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;    // change to 2L and old files stop loading

    public static int sInstances = 0;                    // static: never serialized

    private final int mId;                               // serialized
    private final String mTitle;                         // serialized
    private final double mRating;                        // serialized
    private final List<Tag> mTags = new ArrayList<>();   // serialized, recursively
    private transient String mUpperTitle;                // transient: derived, not written

    public Note(int id, String title, double rating, String createdBy) {
        super(createdBy);
        mId = id;
        mTitle = title;
        mRating = rating;
        mUpperTitle = title.toUpperCase();
        sInstances++;
    }

    public Note tag(String name) {
        mTags.add(new Tag(name));
        return this;
    }

    public String getUpperTitle() {
        return mUpperTitle;
    }

    @Serial
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();                          // the normal fields
        if (mRating < 0 || mRating > 5) {                // validate: the stream may lie
            throw new InvalidObjectException("rating out of range: " + mRating);
        }
        mUpperTitle = mTitle.toUpperCase();              // restore the transient field
    }

    @Override
    public String toString() {
        return "Note[%d, %s, %.1f, tags=%s, by=%s, upper=%s]"
                .formatted(mId, mTitle, mRating, mTags, mCreatedBy, mUpperTitle);
    }
}
