package at.htlleonding.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/** A decorator: wraps any InputStream and counts the bytes that pass through. */
public class CountingInputStream extends FilterInputStream {

    private long mCount;

    public CountingInputStream(InputStream in) {
        super(in);                                   // the wrapped stream lives in the field "in"
    }

    @Override
    public int read() throws IOException {
        int b = super.read();
        if (b != -1) {
            mCount++;
        }
        return b;
    }

    @Override
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int n = super.read(buffer, offset, length);
        if (n > 0) {
            mCount += n;
        }
        return n;
    }

    public long count() {
        return mCount;
    }
}
