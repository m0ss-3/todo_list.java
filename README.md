# Java To-Do List

A command-line To-Do List application written in Java that lets users add, view, and delete tasks with persistent file storage.

## Features
- **Add tasks** with descriptions and priority levels (`Low`, `Medium`, `High`)
- **Duplicate detection** to prevent adding the same task twice in the current session
- **View list** of saved tasks loaded from `MyToDoList.txt`
- **Delete tasks** by their list number and automatically update the file
- **Persistent storage** using a local `MyToDoList.txt` file

## Files
- `TestToDoList.java` — Driver class containing the `main` method that launches the menu
- `ToDoList.java` — Core class handling menu navigation, task management, and file I/O

## Requirements
- Java Development Kit (JDK) installed (`java` and `javac` available in your terminal)

## How to Run
1. Clone this repository:
   ```bash
   git clone [https://github.com/m0ss-3/](https://github.com/m0ss-3/)<your-repo-name>.git
   cd <your-repo-name>
