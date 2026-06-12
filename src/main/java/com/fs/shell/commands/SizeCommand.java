package com.fs.shell.commands;

import com.fs.model.FileNode;
import com.fs.shell.Shell;

public class SizeCommand implements Command {

    @Override
    public String name() { return "size"; }

    @Override
    public String usage() { return "size  — total size of current directory (recursive)"; }

    @Override
    public void execute(String[] args, Shell shell) {
        long bytes = shell.getCwd().getSize();
        shell.println(shell.getCwd().getPath() + ": " + FileNode.formatSize(bytes) + " (" + bytes + " bytes)");
    }
}
