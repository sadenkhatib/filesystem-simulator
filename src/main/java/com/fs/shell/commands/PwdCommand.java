package com.fs.shell.commands;

import com.fs.shell.Shell;

public class PwdCommand implements Command {

    @Override
    public String name() { return "pwd"; }

    @Override
    public String usage() { return "pwd  — print current directory path"; }

    @Override
    public void execute(String[] args, Shell shell) {
        shell.println(shell.getCwd().getPath());
    }
}
