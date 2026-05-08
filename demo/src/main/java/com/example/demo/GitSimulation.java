package com.example.demo;

public class GitSimulation {
    public static void main(String[] args) {
        // Main simulation logic
        Repository repo = new Repository("MyRepo");
        repo.addFolder("src");
        repo.addFile("src", "Main.java");
        repo.addBranch("dev");
        repo.cloneRepository();
    }
}