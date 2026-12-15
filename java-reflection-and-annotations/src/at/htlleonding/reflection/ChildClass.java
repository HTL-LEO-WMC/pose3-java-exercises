package at.htlleonding.reflection;

class ChildClass extends BaseClass implements BaseInterface {

    private final String mText;

    public ChildClass(String text) {
        mText = text;
    }

    @Override
    public String getText() {
        return mText;
    }

    @Override
    protected void processData(int size) {
        System.out.println("    processData(" + size + ") ran");
    }

    @Override
    int getSize() {
        return 1;
    }

    private void calculate() {
        System.out.println("    calculate() ran, private or not");
    }

    void explode() {
        throw new IllegalStateException("boom from explode()");
    }
}
