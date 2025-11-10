#!/bin/bash

echo "================================"
echo "    TODO List Application"
echo "================================"
echo

# Create output directory if it doesn't exist
if [ ! -d "out" ]; then
    echo "Creating output directory..."
    mkdir out
fi

# Compile Java files
echo "Compiling Java files..."
javac -d out src/todo/*.java

# Check if compilation was successful
if [ $? -ne 0 ]; then
    echo
    echo "ERROR: Compilation failed!"
    echo "Please check your Java installation and source files."
    read -p "Press Enter to continue..."
    exit 1
fi

echo "Compilation successful!"
echo
echo "Starting TODO List Application..."
echo

# Run the application
java -cp out todo.MainApplication

# Check if application ran successfully
if [ $? -ne 0 ]; then
    echo
    echo "ERROR: Application failed to start!"
    echo "Please check your Java installation."
    read -p "Press Enter to continue..."
    exit 1
fi

echo
echo "Application closed."
read -p "Press Enter to continue..."