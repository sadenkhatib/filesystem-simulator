package com.fs.path;

import com.fs.model.DirectoryNode;
import com.fs.model.FileNode;
import com.fs.model.FileSystemNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PathResolverTest {

    private DirectoryNode root;
    private DirectoryNode home;
    private DirectoryNode user;
    private FileNode resume;

    @BeforeEach
    void setUp() {
        root = new DirectoryNode("", null);
        home = new DirectoryNode("home", root);
        root.addChild(home);
        user = new DirectoryNode("user", home);
        home.addChild(user);
        resume = new FileNode("resume.pdf", 1000, user);
        user.addChild(resume);
    }

    @Test
    void resolveAbsolutePath() throws PathNotFoundException {
        FileSystemNode node = PathResolver.resolve(root, root, "/home/user/resume.pdf");
        assertEquals(resume, node);
    }

    @Test
    void resolveRelativePath() throws PathNotFoundException {
        FileSystemNode node = PathResolver.resolve(root, home, "user/resume.pdf");
        assertEquals(resume, node);
    }

    @Test
    void resolveDoubleDot() throws PathNotFoundException {
        FileSystemNode node = PathResolver.resolve(root, user, "..");
        assertEquals(home, node);
    }

    @Test
    void resolveDoubleDotAtRoot() throws PathNotFoundException {
        FileSystemNode node = PathResolver.resolve(root, root, "..");
        assertEquals(root, node);
    }

    @Test
    void resolveDot() throws PathNotFoundException {
        FileSystemNode node = PathResolver.resolve(root, user, ".");
        assertEquals(user, node);
    }

    @Test
    void resolveRootSlash() throws PathNotFoundException {
        FileSystemNode node = PathResolver.resolve(root, user, "/");
        assertEquals(root, node);
    }

    @Test
    void resolveDoubleDotChain() throws PathNotFoundException {
        FileSystemNode node = PathResolver.resolve(root, user, "../../..");
        assertEquals(root, node);
    }

    @Test
    void missingPathThrows() {
        assertThrows(PathNotFoundException.class,
                () -> PathResolver.resolve(root, root, "/home/nobody"));
    }

    @Test
    void resolveDirectoryFailsOnFile() {
        assertThrows(PathNotFoundException.class,
                () -> PathResolver.resolveDirectory(root, user, "resume.pdf"));
    }
}
