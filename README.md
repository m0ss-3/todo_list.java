# java to-do list

a command-line to-do list application written in java that lets users add, view, and delete tasks with persistent file storage.

## features
- **add tasks** with descriptions and priority levels (`low`, `medium`, `high`)
- **duplicate detection** to prevent adding the same task twice in the current session
- **view list** of saved tasks loaded from `mytodolist.txt`
- **delete tasks** by their list number and automatically update the file
- **persistent storage** using a local `mytodolist.txt` file

## files
- `testtodolist.java` — driver class containing the `main` method that launches the menu
- `todolist.java` — core class handling menu navigation, task management, and file i/o

## requirements
- java development kit (jdk) installed (`java` and `javac` available in your terminal)

## how to run
1. clone this repository:
   ```bash
   git clone [https://github.com/m0ss-3/](https://github.com/m0ss-3/)<your-repo-name>.git
   cd <your-repo-name>
   ```
