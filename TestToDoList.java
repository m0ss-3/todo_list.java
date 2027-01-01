/*
    - TestToDoList.java
    a driver program that utilize user's client to-do list
*/

public class TestToDoList {
    public static void main (String[] args) {
        
        // instantiation of ToDoList object
        ToDoList toDoList = new ToDoList();

        // open up the user's list menu to begin the program from here
        toDoList.menu();
    }
}
