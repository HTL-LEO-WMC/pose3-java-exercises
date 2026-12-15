package at.htlleonding.generics;

// Step 5: an enum that also implements an interface, the case for a multiple bound
public enum Snapshot implements IFrame {
    SMALL(640), MEDIUM(1280), LARGE(1920);

    private final int mWidth;

    Snapshot(int width) {
        mWidth = width;
    }

    @Override
    public int getWidth() {
        return mWidth;
    }
}
