package at.htlleonding.nio;

import java.nio.file.FileSystems;
import java.nio.file.Path;

public class PathLab {

    public static void main(String[] args) {
        Path p = Path.of("sample", "docs", "notes.md");    // joined with the platform separator

        System.out.println("path:        " + p);
        System.out.println("file name:   " + p.getFileName());
        System.out.println("parent:      " + p.getParent());
        System.out.println("root:        " + p.getRoot());           // null: relative
        System.out.println("name count:  " + p.getNameCount());
        System.out.println("name(1):     " + p.getName(1));
        System.out.println("absolute?    " + p.isAbsolute());
        System.out.println("absolute:    " + p.toAbsolutePath());    // your folder differs

        Path base = Path.of("sample/docs");
        System.out.println("resolve:     " + base.resolve("a.txt"));
        System.out.println("sibling:     " + base.resolveSibling("img"));
        Path up = base.resolve("../img/logo.png");
        System.out.println("with ..:     " + up);
        System.out.println("normalized:  " + up.normalize());
        System.out.println("relativize:  " + Path.of("sample/docs").relativize(Path.of("sample/img/logo.png")));
        System.out.println("equal?       " + Path.of("sample/./docs/../docs").normalize().equals(base));

        System.out.println("separator:   " + FileSystems.getDefault().getSeparator());
        System.out.println("attr views:  " + FileSystems.getDefault().supportedFileAttributeViews());
    }
}
