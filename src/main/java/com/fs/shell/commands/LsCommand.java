package com.fs.shell.commands;

import com.fs.model.FileSystemNode;
import com.fs.shell.Shell;

public class LsCommand implements Command {

    @Override
    public String name() { return "ls"; }

    @Override
    public String usage() { return "ls  — list contents of the current directory"; }

    @Override
    public void execute(String[] args, Shell shell) {
        var children = shell.getCwd().getChildren();
        if (children.isEmpty()) {
            shell.println("(empty)");
            return;
        }
        children.values().stream()
                .sorted((a, b) -> {
                    if (a.isDirectory() != b.isDirectory()) return a.isDirectory() ? -1 : 1;
                    return a.getName().compareToIgnoreCase(b.getName());
                })
                .forEach(node -> shell.println("  " + node));
    }
}
