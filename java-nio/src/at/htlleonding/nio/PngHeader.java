package at.htlleonding.nio;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/** Extension 1: read the dimensions of a PNG from its first 24 bytes with a mapped buffer. */
public class PngHeader {

    public static void main(String[] args) throws IOException {
        Path png = Path.of(args.length > 0 ? args[0] : "sample/img/logo.png");

        try (FileChannel ch = FileChannel.open(png, StandardOpenOption.READ)) {
            MappedByteBuffer map = ch.map(FileChannel.MapMode.READ_ONLY, 0, Math.min(ch.size(), 24));

            byte[] signature = new byte[8];
            map.get(signature);                                        // 89 50 4E 47 0D 0A 1A 0A
            int chunkLength = map.getInt();                            // 13 for IHDR
            byte[] type = new byte[4];
            map.get(type);
            int width = map.getInt();                                  // big-endian, as PNG specifies
            int height = map.getInt();

            System.out.printf("signature ok? %b, chunk %s of %d bytes, %d x %d pixels%n",
                    signature[1] == 'P' && signature[2] == 'N' && signature[3] == 'G',
                    new String(type, StandardCharsets.US_ASCII), chunkLength, width, height);
        }
    }
}
