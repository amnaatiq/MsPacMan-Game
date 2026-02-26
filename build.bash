#!/bin/bash
# Build script for Assignment 3

# Compile all Java files
javac Json.java
javac Tile.java
javac MsPacman.java
javac Model.java
javac View.java
javac Controller.java
javac Game.java

# Run the program
java Game
