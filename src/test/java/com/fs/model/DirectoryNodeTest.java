package com.fs.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DirectoryNodeTest {

    @Test
    void emptyDirectoryHasZeroSize() {
        DirectoryNode dir = new DirectoryNode("root", null);
        assertEquals(0, dir.getSize());
    }

    @Test
    void flatDirectorySumsFileSizes() {
        DirectoryNode dir = new DirectoryNode("root", null);
        dir.addChild(new FileNode("a.txt", 100, dir));
        dir.addChild(new FileNode("b.txt", 200, dir));
        dir.addChild(new FileNode("c.txt", 300, dir));
        assertEquals(600, dir.getSize());
    }

    @Test
    void nestedDirectorySumsRecursively() {
        DirectoryNode root = new DirectoryNode("root", null);
        DirectoryNode sub = new DirectoryNode("sub", root);
        root.addChild(sub);
        root.addChild(new FileNode("top.txt", 1000, root));
        sub.addChild(new FileNode("deep.txt", 500, sub));

        DirectoryNode subsub = new DirectoryNode("subsub", sub);
        subsub.addChild(new FileNode("deeper.txt", 250, subsub));
        sub.addChild(subsub);

        assertEquals(1750, root.getSize());
        assertEquals(750, sub.getSize());
        assertEquals(250, subsub.getSize());
    }

    @Test
    void fileNodeReturnsItsOwnSize() {
        FileNode f = new FileNode("file.txt", 42, null);
        assertEquals(42, f.getSize());
        assertFalse(f.isDirectory());
    }

    @Test
    void negativeFileSizeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new FileNode("bad.txt", -1, null));
    }

    @Test
    void pathBuildsCorrectly() {
        DirectoryNode root = new DirectoryNode("", null);
        DirectoryNode home = new DirectoryNode("home", root);
        root.addChild(home);
        FileNode f = new FileNode("file.txt", 10, home);
        home.addChild(f);

        assertEquals("/", root.getPath());
        assertEquals("/home", home.getPath());
        assertEquals("/home/file.txt", f.getPath());
    }
}
