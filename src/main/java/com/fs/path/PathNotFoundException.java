package com.fs.path;

public class PathNotFoundException extends Exception {
    public PathNotFoundException(String path) {
        super("No such file or directory: " + path);
    }
}
