package com.fs.shell.commands;

import com.fs.shell.Shell;

public class ExitCommand implements Command {

    @Override
    public String name() { return "exit"; }

    @Override
    public String usage() { return "exit  — quit the simulator"; }

    @Override
    public void execute(String[] args, Shell shell) {
        shell.println("Bye.");
        shell.stop();
    }
}
