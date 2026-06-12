package com.fs.shell;

import com.fs.model.DirectoryNode;
import com.fs.model.FileNode;
import com.fs.seed.SeedData;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ShellIntegrationTest {

    private String run(DirectoryNode root, String commands) throws IOException {
        ByteArrayInputStream in = new ByteArrayInputStream(
                commands.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buf, true, StandardCharsets.UTF_8);
        new Shell(root, in, out).run();
        return buf.toString(StandardCharsets.UTF_8);
    }

    @Test
    void pwdAtRootPrintsSlash() throws IOException {
        String output = run(SeedData.build(), "pwd\nexit\n");
        assertTrue(output.contains("/\n") || output.contains("/ "), output);
    }

    @Test
    void cdAndPwd() throws IOException {
        String output = run(SeedData.build(), "cd home/user\npwd\nexit\n");
        assertTrue(output.contains("/home/user"), output);
    }

    @Test
    void lsListsChildren() throws IOException {
        String output = run(SeedData.build(), "cd home/user/documents\nls\nexit\n");
        assertTrue(output.contains("resume.pdf"), output);
        assertTrue(output.contains("notes.txt"), output);
    }

    @Test
    void sizeReportsCorrectBytes() throws IOException {
        String output = run(SeedData.build(), "cd home/user/documents\nsize\nexit\n");
        assertTrue(output.contains("113664 bytes"), output);
    }

    @Test
    void cdDoubleDot() throws IOException {
        String output = run(SeedData.build(), "cd home/user/documents\ncd ..\npwd\nexit\n");
        assertTrue(output.contains("/home/user"), output);
    }

    @Test
    void cdAbsolutePath() throws IOException {
        String output = run(SeedData.build(), "cd /var/log\npwd\nexit\n");
        assertTrue(output.contains("/var/log"), output);
    }

    @Test
    void unknownCommandGivesError() throws IOException {
        String output = run(SeedData.build(), "foo\nexit\n");
        assertTrue(output.contains("command not found"), output);
    }

    @Test
    void sizeOnEmptyDirectory() throws IOException {
        DirectoryNode root = new DirectoryNode("", null);
        DirectoryNode empty = new DirectoryNode("empty", root);
        root.addChild(empty);
        String output = run(root, "cd empty\nsize\nexit\n");
        assertTrue(output.contains("0 B") || output.contains("0 bytes"), output);
    }

    @Test
    void treeOutputContainsNestedFiles() throws IOException {
        String output = run(SeedData.build(), "tree\nexit\n");
        assertTrue(output.contains("home/"), output);
        assertTrue(output.contains("resume.pdf"), output);
        assertTrue(output.contains("syslog"), output);
    }
}
