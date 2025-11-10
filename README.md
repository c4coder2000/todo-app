# TODO List Application

_Simple Java Swing-based TODO manager with persistence_

## 🚀 Quick Start

### Windows Users (EASIEST)

**Just double-click `run.bat`** - That's it! The script will:

- Create the output directory automatically
- Compile all Java files
- Launch the application
- Show helpful error messages if something goes wrong

### Alternative Methods

1. **Compile only**: Double-click `compile.bat`
2. **PowerShell**: `.\run.bat` or `.\compile.bat`
3. **Command Prompt**: `run.bat` or `compile.bat`

### Linux/Mac Users

```bash
chmod +x run.sh
./run.sh
```

### Manual Method (if scripts don't work)

```bash
mkdir out
javac -d out src/todo/*.java
java -cp out todo.MainApplication
```

## 📋 What You'll See

- Modern Swing GUI with date/time pickers
- Task list with search functionality
- Add/Edit/Delete tasks with priorities
- Automatic JSON persistence (saves to `tasks.json`)
- Color-coded tasks by priority
- Category management and filtering

## 📁 Project Structure

```
📁 sc_oel/
├── 🚀 run.bat          # Windows: Double-click to run!
├── 🔨 compile.bat      # Windows: Compile only
├── 🚀 run.sh           # Linux/Mac: Run script
├── 📁 src/todo/        # Java source files
├── 📄 README.md        # This file
├── 📄 tasks.json       # Auto-generated task data
└── 📁 out/             # Compiled classes (auto-created)
```

## ✅ Features Implemented

- **Object-Oriented Design** (inheritance, polymorphism, encapsulation)
- **GUI with Swing components**
- **CRUD operations** (Create, Read, Update, Delete)
- **Task prioritization** (High, Medium, Low)
- **Category management** (Work, Personal, Study)
- **Date/Time selection** with spinners
- **Search functionality**
- **JSON persistence** (no external libraries)
- **Priority-based color coding**
- **Filtering and grouping options**

## 💻 Requirements

- Java 8 or higher
- No external libraries needed (pure Java + Swing)

## 🎓 Academic Notes

This project demonstrates:

- **Classes**: Task, SimpleTask, TimedTask, Category, TaskManager, TaskSerializer
- **Inheritance**: SimpleTask and TimedTask extend Task
- **Polymorphism**: Task.getDisplayType() overridden in subclasses
- **Encapsulation**: Private fields with public getters/setters
- **Data Structures**: ArrayList, DefaultListModel for UI binding
- **File I/O**: JSON serialization without external libraries
- **GUI Programming**: Swing components, event handling, custom renderers

## 🔧 Troubleshooting

- **"java is not recognized"**: Install Java JDK and add to PATH
- **Permission denied**: Right-click scripts → "Run as administrator"
- **Compilation errors**: Check that all .java files are in src/todo/
- **App won't start**: Make sure you're in the project root directory

How to run (Windows / PowerShell):

1. Open PowerShell in the project root (where `src` is).
2. Compile:

```powershell
javac -d out src\todo\*.java
```

3. Run:

```powershell
java -cp out todo.MainApplication
```

Simulated Git / collaboration notes (in-code comments):

- Each file contains a `// Commit:` comment indicating a logical commit point.
- For collaboration: push to a shared Git repo, use feature branches like `feature/ui`, `feature/model`, and create pull requests for review.

Academic notes:

- The code is intentionally simple for teaching: persistence and advanced error handling are omitted.
- To extend: add persistence (file/DB), undo/redo, or category management UI.
