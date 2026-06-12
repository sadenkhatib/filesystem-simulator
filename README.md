# File System Simulator

A small Java CLI that simulates a file system in memory - directories containing
files, each file with a size. Built for the assignment that asked for `cd`, `ls`
and a recursive `size` command. I also threw in a few extra commands (`pwd`,
`tree`, `help`, `exit`) since they were easy and made testing it out a lot nicer.

## How it's put together

The core idea is a tree made of two kinds of nodes - this is basically the
Composite pattern:

- `FileSystemNode` - abstract base class, shared stuff like name, parent, path
- `FileNode` - a leaf, just holds a size
- `DirectoryNode` - a branch, holds a map of children (other directories or files)

The whole point of this setup is that `size` becomes really simple. A directory's
size is just the sum of its children's sizes, and since a child directory's size
is computed the same way, calling `getSize()` on the root recurses all the way
down automatically:

```java
public long getSize() {
    return children.values().stream()
            .mapToLong(FileSystemNode::getSize)
            .sum();
}
```

For the CLI itself, each command (`cd`, `ls`, `size`, etc.) is its own small
class that implements a `Command` interface. The `Shell` class just runs a
read-eval-print loop and looks up the right command by name. Keeping commands
separate made it easy to add the extra ones without touching existing code.

Path handling (`/abs/path`, `relative/path`, `..`, `.`) lives in one place,
`PathResolver`, so I could test it on its own without worrying about the shell.

## Project layout

```
src/main/java/com/fs/
  Main.java                 starts everything up
  model/
    FileSystemNode.java
    FileNode.java
    DirectoryNode.java
  path/
    PathResolver.java
    PathNotFoundException.java
  shell/
    Shell.java
    commands/
      Command.java
      CdCommand.java, LsCommand.java, SizeCommand.java,
      PwdCommand.java, TreeCommand.java, HelpCommand.java, ExitCommand.java
  seed/
    SeedData.java           builds the sample tree below on startup

src/test/java/com/fs/
  model/DirectoryNodeTest.java
  path/PathResolverTest.java
  shell/ShellIntegrationTest.java
```

## Running it

You'll need JDK 17+ and Maven 3.8+.

```bash
mvn -q package -DskipTests
java -jar target/filesystem-simulator.jar
```

or skip the jar and run it straight from Maven:

```bash
mvn -q exec:java -Dexec.mainClass=com.fs.Main
```

## Running the tests

```bash
mvn test
```

There are 24 tests across three classes:

- `DirectoryNodeTest` - checks `getSize()` adds up correctly, including nested folders
- `PathResolverTest` - covers absolute/relative paths, `.`, `..`, and bad paths
- `ShellIntegrationTest` - runs the shell end to end through piped input/output

## Trying it out

Everything below is the same seed data the app loads on startup, so you can
follow along:

```
File System Simulator — type 'help' for commands.
/> tree
/
├── home/
│   └── user/
│       ├── documents/
│       │   ├── cover_letter.docx (22.0 KB)
│       │   ├── notes.txt (4.0 KB)
│       │   └── resume.pdf (85.0 KB)
│       ├── pictures/
│       │   ├── profile.png (512.0 KB)
│       │   └── vacation.jpg (3.2 MB)
│       └── .bashrc (2.0 KB)
├── usr/
│   └── local/
│       └── bin/
│           ├── app (2.5 MB)
│           └── helper.sh (8.0 KB)
└── var/
    └── log/
        ├── auth.log (340.0 KB)
        └── syslog (1.1 MB)

/> cd home/user/documents
/home/user/documents> size
/home/user/documents: 111.0 KB (113664 bytes)
/home/user/documents> cd ..
/home/user> pwd
/home/user
/home/user> cd /var/log
/var/log> size
/var/log: 1,467.4 KB (1501593 bytes)
/var/log> cd /
/> size
/: 7.8 MB (8126668 bytes)
/> exit
Bye.
```

## Seed data

This is the tree `SeedData.build()` creates in memory when the app starts -
no files or database, it's all just Java objects:

```
/
├── home/
│   └── user/
│       ├── documents/
│       │   ├── resume.pdf         (85 KB)
│       │   ├── cover_letter.docx  (22 KB)
│       │   └── notes.txt          (4 KB)
│       ├── pictures/
│       │   ├── vacation.jpg       (3.2 MB)
│       │   └── profile.png        (512 KB)
│       └── .bashrc                (2 KB)
├── var/
│   └── log/
│       ├── syslog                 (1.1 MB)
│       └── auth.log               (340 KB)
└── usr/
    └── local/
        └── bin/
            ├── app                (2.5 MB)
            └── helper.sh          (8 KB)
```
</content>
