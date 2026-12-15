package at.htlleonding.generics;

import java.util.Arrays;
import java.util.NoSuchElementException;

// Step 4: an array-backed stack. Generic array creation is not allowed, so the JDK's own trick is used.
public class Stack<T> {

    private T[] mItems;
    private int mSize;

    @SuppressWarnings("unchecked")
    public Stack(int capacity) {
        mItems = (T[]) new Object[capacity];     // new T[capacity] does not compile
    }

    public void push(T item) {
        if (mSize == mItems.length) {
            mItems = Arrays.copyOf(mItems, mItems.length * 2);
        }
        mItems[mSize++] = item;
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("stack is empty");
        }
        T item = mItems[--mSize];
        mItems[mSize] = null;                    // let the garbage collector have it
        return item;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("stack is empty");
        }
        return mItems[mSize - 1];
    }

    public boolean isEmpty() {
        return mSize == 0;
    }

    public int size() {
        return mSize;
    }
}
