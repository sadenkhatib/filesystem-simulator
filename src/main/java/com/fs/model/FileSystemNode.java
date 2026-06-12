package com.fs.model;

public abstract class FileSystemNode {

    protected final String name;
    protected DirectoryNode parent;

    protected FileSystemNode(String name, DirectoryNode parent) {
        this.name = name;
        this.parent = parent;
    }

    public String getName() {
        return name;
    }

    public DirectoryNode getParent() {
        return parent;
    }

    public String getPath() {
        if (parent == null) return "/";
        String parentPath = parent.getPath();
        return parentPath.equals("/") ? "/" + name : parentPath + "/" + name;
    }

    public abstract long getSize();

    public abstract boolean isDirectory();
}
