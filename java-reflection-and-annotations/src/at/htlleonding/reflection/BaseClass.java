package at.htlleonding.reflection;

import java.util.List;

abstract class BaseClass {

    public List<String> getStrings() {
        return List.of();
    }

    protected abstract void processData(int size);

    int getSize() {
        return 0;
    }

    private void calculate() {
    }
}
