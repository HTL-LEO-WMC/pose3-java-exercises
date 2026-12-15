package at.htlleonding.io;

/** NOT Serializable on purpose: its part is rebuilt by the no-argument constructor on deserialization. */
public class Entity {

    protected String mCreatedBy;

    public Entity() {
        mCreatedBy = "unknown";                      // runs when a Serializable subclass is read back
    }

    public Entity(String createdBy) {
        mCreatedBy = createdBy;
    }

    public String getCreatedBy() {
        return mCreatedBy;
    }
}
