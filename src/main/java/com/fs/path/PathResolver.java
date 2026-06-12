package com.fs.path;

import com.fs.model.DirectoryNode;
import com.fs.model.FileSystemNode;

public class PathResolver {

    private PathResolver() {}

    public static FileSystemNode resolve(DirectoryNode root, DirectoryNode cwd, String path)
            throws PathNotFoundException {

        if (path == null || path.isBlank()) return cwd;

        DirectoryNode start = path.startsWith("/") ? root : cwd;
        String normalised = path.startsWith("/") ? path.substring(1) : path;

        if (normalised.isEmpty()) return root;

        String[] parts = normalised.split("/");
        FileSystemNode current = start;

        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) continue;

            if (part.equals("..")) {
                if (current instanceof DirectoryNode d && d.getParent() != null) {
                    current = d.getParent();
                }
                continue;
            }

            if (!(current instanceof DirectoryNode dir)) {
                throw new PathNotFoundException(path);
            }

            FileSystemNode child = dir.getChild(part);
            if (child == null) throw new PathNotFoundException(path);
            current = child;
        }

        return current;
    }

    public static DirectoryNode resolveDirectory(DirectoryNode root, DirectoryNode cwd, String path)
            throws PathNotFoundException {
        FileSystemNode node = resolve(root, cwd, path);
        if (!node.isDirectory()) {
            throw new PathNotFoundException(path + " (not a directory)");
        }
        return (DirectoryNode) node;
    }
}
