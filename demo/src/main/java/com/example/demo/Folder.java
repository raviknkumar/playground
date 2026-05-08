package com.example.demo;

import java.util.ArrayList;
import java.util.List;

class Folder {
    private final String name;

    private List<String> files;

    public Folder(String name) {
        this.name = name;
        this.files = new ArrayList<>();
    }

    public void addFile(String fileName) {
        files.add(fileName);
    }

    @Override
    public Folder clone() {
        Folder clone = new Folder(this.name);
        clone.files = new ArrayList<>(this.files);
        return clone;
    }
}
