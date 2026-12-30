/*
    - TestToDoList.java

    a driver program to utilize user client's to do list
*/

public class TestToDoList {
    public static void main (String[] args) {
        
        // instantiation of ToDoList object
        ToDoList userList = new ToDoList();

        // open the user's list menu to begin the program from there
        userList.menu();
    }
}