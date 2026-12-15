package at.htlleonding.nio;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ChannelLab {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("out"));
        Path data = Path.of("out/data.bin");

        // 1. write: a header at offset 0, then a marker at offset 16
        try (FileChannel ch = FileChannel.open(data,
                StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            ByteBuffer header = ByteBuffer.allocate(8).putInt(0xCAFEBABE).putInt(1);
            header.flip();                                         // filling -> draining
            while (header.hasRemaining()) {
                ch.write(header);                                  // may write fewer bytes than asked
            }
            ch.position(16);                                       // random access: jump ahead
            ch.write(StandardCharsets.US_ASCII.encode("END"));
            System.out.println("wrote " + ch.size() + " bytes, position now " + ch.position());
        }

        // 2. read: the fill, flip, drain, clear loop
        try (FileChannel ch = FileChannel.open(data, StandardOpenOption.READ)) {
            ByteBuffer buf = ByteBuffer.allocate(8);              // deliberately small: several rounds
            int round = 0;
            while (ch.read(buf) != -1) {
                buf.flip();
                StringBuilder hex = new StringBuilder();
                while (buf.hasRemaining()) {
                    hex.append(String.format("%02x ", buf.get()));
                }
                System.out.println("round " + (++round) + ": " + hex);
                buf.clear();
            }
        }

        // 3. transferTo: copy without the bytes entering the heap
        Path copy = Path.of("out/data-copy.bin");
        try (FileChannel in = FileChannel.open(data, StandardOpenOption.READ);
             FileChannel out = FileChannel.open(copy,
                     StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            long pos = 0;
            long size = in.size();
            while (pos < size) {
                pos += in.transferTo(pos, size - pos, out);
            }
            System.out.println("transferred " + pos + " bytes, mismatch at: " + Files.mismatch(data, copy));
        }

        // 4. map: the buffer IS the file
        try (FileChannel ch = FileChannel.open(copy, StandardOpenOption.READ, StandardOpenOption.WRITE)) {
            MappedByteBuffer map = ch.map(FileChannel.MapMode.READ_WRITE, 0, ch.size());
            System.out.printf("mapped magic %08x, version %d%n", map.getInt(0), map.getInt(4));
            map.putInt(4, map.getInt(4) + 1);                      // written to the file by the OS
            map.force();
        }
        try (FileChannel ch = FileChannel.open(copy, StandardOpenOption.READ)) {
            ByteBuffer version = ByteBuffer.allocate(4);
            ch.read(version, 4);
            System.out.println("version after mapping: " + version.flip().getInt());
        }

        // 5. bridge: a channel handed to java.io code
        try (FileChannel ch = FileChannel.open(Path.of("sample/docs/a.txt"), StandardOpenOption.READ);
             InputStream in = Channels.newInputStream(ch);
             BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            System.out.println("first line via Channels.newInputStream: " + reader.readLine());
        }
    }
}
