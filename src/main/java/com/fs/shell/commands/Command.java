package com.fs.shell.commands;

import com.fs.shell.Shell;

public interface Command {
    String name();
    String usage();
    void execute(String[] args, Shell shell);
}
