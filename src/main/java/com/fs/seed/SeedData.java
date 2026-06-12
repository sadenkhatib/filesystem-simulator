package com.fs.seed;

import com.fs.model.DirectoryNode;
import com.fs.model.FileNode;

public class SeedData {

    private SeedData() {}

    public static DirectoryNode build() {
        DirectoryNode root = new DirectoryNode("", null);

        DirectoryNode home = dir("home", root);
        DirectoryNode user = dir("user", home);
        DirectoryNode documents = dir("documents", user);
        file("resume.pdf", 85 * 1024, documents);
        file("cover_letter.docx", 22 * 1024, documents);
        file("notes.txt", 4 * 1024, documents);

        DirectoryNode pictures = dir("pictures", user);
        file("vacation.jpg", (long)(3.2 * 1024 * 1024), pictures);
        file("profile.png", 512 * 1024, pictures);

        file(".bashrc", 2 * 1024, user);

        DirectoryNode var = dir("var", root);
        DirectoryNode log = dir("log", var);
        file("syslog", (long)(1.1 * 1024 * 1024), log);
        file("auth.log", 340 * 1024, log);

        DirectoryNode usr = dir("usr", root);
        DirectoryNode local = dir("local", usr);
        DirectoryNode bin = dir("bin", local);
        file("app", (long)(2.5 * 1024 * 1024), bin);
        file("helper.sh", 8 * 1024, bin);

        return root;
    }

    private static DirectoryNode dir(String name, DirectoryNode parent) {
        DirectoryNode d = new DirectoryNode(name, parent);
        parent.addChild(d);
        return d;
    }

    private static void file(String name, long size, DirectoryNode parent) {
        parent.addChild(new FileNode(name, size, parent));
    }
}
