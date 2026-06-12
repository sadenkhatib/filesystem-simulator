package com.fs.shell;

import com.fs.model.DirectoryNode;
import com.fs.shell.commands.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class Shell {

    private final DirectoryNode root;
    private DirectoryNode cwd;
    private boolean running = true;
    private final Map<String, Command> commands = new LinkedHashMap<>();
    private final BufferedReader in;
    private final PrintStream out;

    public Shell(DirectoryNode root, InputStream in, PrintStream out) {
        this.root = root;
        this.cwd = root;
        this.in = new BufferedReader(new InputStreamReader(in));
        this.out = out;
        register(new CdCommand(), new LsCommand(), new SizeCommand(),
                 new PwdCommand(), new TreeCommand(), new HelpCommand(), new ExitCommand());
    }

    private void register(Command... cmds) {
        for (Command c : cmds) commands.put(c.name(), c);
    }

    public void run() throws IOException {
        println("File System Simulator — type 'help' for commands.");
        while (running) {
            out.print(cwd.getPath() + "> ");
            out.flush();
            String line = in.readLine();
            if (line == null) break;
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+", 2);
            Command cmd = commands.get(parts[0]);
            if (cmd == null) {
                println(parts[0] + ": command not found. Type 'help' for available commands.");
            } else {
                cmd.execute(parts, this);
            }
        }
    }

    public void println(String s) { out.println(s); }
    public void stop() { running = false; }
    public DirectoryNode getRoot() { return root; }
    public DirectoryNode getCwd() { return cwd; }
    public void setCwd(DirectoryNode dir) { this.cwd = dir; }
    public Map<String, Command> getCommands() { return commands; }
}
