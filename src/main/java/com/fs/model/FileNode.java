package com.fs.model;

public class FileNode extends FileSystemNode {

    private final long size;

    public FileNode(String name, long size, DirectoryNode parent) {
        super(name, parent);
        if (size < 0) throw new IllegalArgumentException("File size cannot be negative");
        this.size = size;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public boolean isDirectory() {
        return false;
    }

    @Override
    public String toString() {
        return name + " (" + formatSize(size) + ")";
    }

    public static String formatSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.1f KB", bytes / 1024.0);
        if (bytes < 1024 * 1024 * 1024) return String.format("%.1f MB", bytes / (1024.0 * 1024));
        return String.format("%.1f GB", bytes / (1024.0 * 1024 * 1024));
    }
}
