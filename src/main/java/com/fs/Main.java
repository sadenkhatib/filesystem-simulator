package com.fs;

import com.fs.model.DirectoryNode;
import com.fs.seed.SeedData;
import com.fs.shell.Shell;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        DirectoryNode root = SeedData.build();
        Shell shell = new Shell(root, System.in, System.out);
        shell.run();
    }
}
