package com.fs.shell.commands;

import com.fs.model.DirectoryNode;
import com.fs.path.PathNotFoundException;
import com.fs.path.PathResolver;
import com.fs.shell.Shell;

public class CdCommand implements Command {

    @Override
    public String name() { return "cd"; }

    @Override
    public String usage() { return "cd <path>  — change current directory (supports relative, absolute, ..)"; }

    @Override
    public void execute(String[] args, Shell shell) {
        if (args.length < 2) {
            shell.setCwd(shell.getRoot());
            return;
        }
        try {
            DirectoryNode target = PathResolver.resolveDirectory(shell.getRoot(), shell.getCwd(), args[1]);
            shell.setCwd(target);
        } catch (PathNotFoundException e) {
            shell.println("cd: " + e.getMessage());
        }
    }
}
