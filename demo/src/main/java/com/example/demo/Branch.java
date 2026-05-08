package com.example.demo;

import java.util.HashMap;
import java.util.Map;

class Branch {
    private final String name;

    private final Map<String, Folder> folders;

    public Branch(String name) {
        this.name = name;
        this.folders = new HashMap<>();
    }

    public void createFolder(String folderName) {
        if (folders.containsKey(folderName)) {
            throw new IllegalArgumentException("Folder already exists");
        }
        folders.put(folderName, new Folder(folderName));
        System.out.println("Folder " + folderName + " created.");
    }

    public void addFileToFolder(String folderName, String fileName) {
        Folder folder = folders.get(folderName);
        if (folder == null) {
            throw new IllegalArgumentException("Folder does not exist");
        }
        folder.addFile(fileName);
        System.out.println("File " + fileName + " added to folder " + folderName + ".");
    }

    public void copyFrom(Branch other) {
        // Copy folders and files from another branch (simplified)
        this.folders.putAll(other.folders);
    }

    @Override
    public Branch clone() {
        Branch clonedBranch = new Branch(this.name);
        for (String folderName : this.folders.keySet()) {
            clonedBranch.folders.put(folderName, this.folders.get(folderName).clone());
        }
        return clonedBranch;
    }
}
