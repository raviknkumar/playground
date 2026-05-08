package com.example.demo;

import java.util.ArrayList;
import java.util.List;

class Repository {
    private final String name;

    private Branch mainBranch;

    private final List<Branch> branches;

    public Repository(String name) {
        this.name = name;
        this.mainBranch = new Branch("main");
        this.branches = new ArrayList<>();
        this.branches.add(mainBranch);
    }

    public void addBranch(String branchName) {
        Branch newBranch = new Branch(branchName);
        newBranch.copyFrom(mainBranch);
        branches.add(newBranch);
        System.out.println("Branch " + branchName + " created.");
    }

    public void addFolder(String folderName) {
        mainBranch.createFolder(folderName);
        System.out.println("Folder " + folderName + " added to main branch.");
    }

    public void addFile(String folderName, String fileName) {
        mainBranch.addFileToFolder(folderName, fileName);
        System.out.println("File " + fileName + " added to folder " + folderName + ".");
    }

    public Repository cloneRepository() {
        Repository clone = new Repository(this.name + "_clone");
        clone.mainBranch = this.mainBranch.clone();
        System.out.println("Repository cloned successfully.");
        return clone;
    }

    // Add more methods as needed
}
