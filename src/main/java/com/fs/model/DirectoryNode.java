package com.fs.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class DirectoryNode extends FileSystemNode {

    private final Map<String, FileSystemNode> children = new LinkedHashMap<>();

    public DirectoryNode(String name, DirectoryNode parent) {
        super(name, parent);
    }

    public void addChild(FileSystemNode node) {
        children.put(node.getName(), node);
    }

    public FileSystemNode getChild(String name) {
        return children.get(name);
    }

    public Map<String, FileSystemNode> getChildren() {
        return Collections.unmodifiableMap(children);
    }

    @Override
    public long getSize() {
        return children.values().stream()
                .mapToLong(FileSystemNode::getSize)
                .sum();
    }

    @Override
    public boolean isDirectory() {
        return true;
    }

    @Override
    public String toString() {
        return name + "/";
    }
}
