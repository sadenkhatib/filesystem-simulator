package com.fs.shell.commands;

import com.fs.shell.Shell;

public class HelpCommand implements Command {

    @Override
    public String name() { return "help"; }

    @Override
    public String usage() { return "help  — list available commands"; }

    @Override
    public void execute(String[] args, Shell shell) {
        shell.println("Available commands:");
        shell.getCommands().values().forEach(cmd -> shell.println("  " + cmd.usage()));
    }
}
