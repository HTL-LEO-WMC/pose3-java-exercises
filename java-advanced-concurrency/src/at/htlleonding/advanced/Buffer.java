package at.htlleonding.advanced;

/** The bounded buffer every version of the producer-consumer problem implements. Given in the starter. */
public interface Buffer<T> {

    /** Adds an item, waiting while the buffer is full. */
    void put(T item) throws InterruptedException;

    /** Removes and returns the oldest item, waiting while the buffer is empty. */
    T take() throws InterruptedException;

    int size();
}
