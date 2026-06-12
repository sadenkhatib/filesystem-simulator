package com.fs.shell.commands;

import com.fs.model.DirectoryNode;
import com.fs.model.FileSystemNode;
import com.fs.shell.Shell;

import java.util.ArrayList;
import java.util.List;

public class TreeCommand implements Command {

    @Override
    public String name() { return "tree"; }

    @Override
    public String usage() { return "tree  — print a recursive directory tree from the current directory"; }

    @Override
    public void execute(String[] args, Shell shell) {
        shell.println(shell.getCwd().getPath());
        print(shell.getCwd(), "", shell);
    }

    private void print(DirectoryNode dir, String prefix, Shell shell) {
        List<FileSystemNode> entries = new ArrayList<>(dir.getChildren().values());
        entries.sort((a, b) -> {
            if (a.isDirectory() != b.isDirectory()) return a.isDirectory() ? -1 : 1;
            return a.getName().compareToIgnoreCase(b.getName());
        });

        for (int i = 0; i < entries.size(); i++) {
            FileSystemNode node = entries.get(i);
            boolean last = (i == entries.size() - 1);
            String connector = last ? "└── " : "├── ";
            shell.println(prefix + connector + node);

            if (node.isDirectory()) {
                String childPrefix = prefix + (last ? "    " : "│   ");
                print((DirectoryNode) node, childPrefix, shell);
            }
        }
    }
}
