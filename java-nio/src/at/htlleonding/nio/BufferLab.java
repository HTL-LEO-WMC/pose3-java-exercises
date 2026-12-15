package at.htlleonding.nio;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class BufferLab {

    public static void main(String[] args) {
        ByteBuffer buf = ByteBuffer.allocate(8);
        show("allocate(8)   ", buf);

        buf.put((byte) 'H').put((byte) 'i');
        show("put 2 bytes   ", buf);
        buf.putInt(42);
        show("putInt(42)    ", buf);

        buf.flip();                                            // limit = position, position = 0
        show("flip()        ", buf);
        System.out.println("   get() -> " + (char) buf.get() + ", get() -> " + (char) buf.get());
        show("after 2 gets  ", buf);
        System.out.println("   getInt() -> " + buf.getInt());
        show("after getInt  ", buf);

        buf.rewind();                                          // read the same data again
        show("rewind()      ", buf);
        buf.get();
        buf.compact();                                         // unread bytes to the front, ready to fill
        show("get, compact()", buf);
        buf.clear();                                           // indexes reset, bytes still there
        show("clear()       ", buf);

        // charsets: text to bytes and back
        Charset utf8 = StandardCharsets.UTF_8;
        ByteBuffer encoded = utf8.encode("Grüße");
        show("encode Grüße  ", encoded);
        CharBuffer decoded = utf8.decode(encoded);
        System.out.println("   decoded -> " + decoded + ", latin-1 bytes: "
                + StandardCharsets.ISO_8859_1.encode("Grüße").remaining());

        // typed access into raw bytes, and byte order
        ByteBuffer word = ByteBuffer.allocate(4).putInt(1);
        System.out.printf("   int 1 big-endian:    %02x %02x %02x %02x%n",
                word.get(0), word.get(1), word.get(2), word.get(3));
        word.clear().order(java.nio.ByteOrder.LITTLE_ENDIAN).putInt(1);
        System.out.printf("   int 1 little-endian: %02x %02x %02x %02x%n",
                word.get(0), word.get(1), word.get(2), word.get(3));
    }

    static void show(String step, ByteBuffer buf) {
        System.out.printf("%s position %d, limit %d, capacity %d, remaining %d%n",
                step, buf.position(), buf.limit(), buf.capacity(), buf.remaining());
    }
}
