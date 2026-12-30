/*
    - ToDoList.java

    The parent class file containing methods, instances,
    and all else needed to make up the skeleton of the class.
*/

// import java.io - file input and output
// import java.util - for array manipulation and user input
import java.io.*;
import java.util.*;

// class ToDoList for driver program, TestToDoList.java
public class ToDoList {
    // create an array called tasks which will hold all contents of the ToDoList,
    //   for the tasks that is
    ArrayList <String> tasks = new ArrayList <String>();

    // create a menu method which will display the title and the menu options
    public void menu() {
        Scanner scan = new Scanner (System.in);

        // display menu
        System.out.println("\n====================================");
        System.out.println("         TO-DO LIST MAIN MENU       ");
        System.out.println("====================================");
        System.out.println("1. Add a task");
        System.out.println("2. View list");
        System.out.println("3. Delete from list");
        System.out.println("4. Exit");
        System.out.println("====================================");

        // prompt user to enter
        System.out.print("Enter your choice (1-4): ");
        int userChoice = scan.nextInt();

        // based on the users choice
        // call a list method to then continue with the program
        switch (userChoice) {

            // start adding tasks to the list
            case 1:
                this.addTask();
                break;
            
            // only view the list
            case 2:
                this.viewList();
                break;

            // delete tasks from the list
            case 3:
                this.deleteTask();
                break;
            
            // exit out of the program
            case 4:
                this.exitList();
                break;
            
            // in case there's an input error, display that there's been an error
            default:
                System.out.println("There's been an error processing this request...");
        }

    }

    // addTask() will focus on the mechanics of adding content to the list
    public void addTask() {
        // create scanner object to read user input
        Scanner scan = new Scanner (System.in);
        String responseToAdd = " "; // will be used in loop, in case they'd like to add more tasks

        // keep track of the number of tasks user has added
        int taskNumber = 1;
        do { 
            // prompt user to enter a task description
            System.out.print("Enter a task description: ");
            String userInput = scan.nextLine(); // read task description

            // prompt user to enter the priority level of said task
            System.out.print("Enter the task's priority level (L - Low) | M - Medium | H - High: ");
            String priorityInput = scan.nextLine().toUpperCase(); 

            // initially its assumed the priority will be low
            String priority = "Low";
            
            // storing the user's input at the first character which has been upper cased
            // to use during switch statement
            char priorityLevel = priorityInput.charAt(0);

            // determined the priorityLevel based on user's input
            switch (priorityLevel) {
                case 'L':
                    priority = "Low";
                    break;

                case 'M':
                    priority = "Medium";
                    break;

                case 'H':
                    priority = "High";
                    break;

                // take note of any errors by displaying error message to the user
                default:
                    System.out.println("There's been an error processing priority level...");
                    break;
                }
            
            // store the task added and priority into variable processedTask
            // then to confirm that it has been added to the list
            // store the contents of processedTask into variable addedTask
            String processedTask = userInput.trim() + " | Priority Level: " + priority;
            String addedTask = "Added task entry: " + processedTask;

            // to prevent duplicate tasks being added by the user
            // its best to incorporate check handling
            boolean isDuplicate = false;

            // the for-each loop will iterate through each task in todo list
            // if a duplicate task has been found then the loop will break
            for (String task : tasks) {
                if (task.equalsIgnoreCase(processedTask)) {
                    isDuplicate = true;
                    break;
                }
            }

            // if duplicate task is found in the user's todo list
            // prompt them about it uregently
            if (isDuplicate) {
                System.out.println("Task is already in your to do list...");

            // otherwise proceed to storing the task inside of the tasks array
            // containing the to do list and the file to the todo list as well 
            } else {
                tasks.add(processedTask);
                System.out.println(addedTask);

                try (FileWriter writer = new FileWriter("MyToDoList.txt", true)) {
                    writer.write(processedTask + "\n");

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            // ask the user if they will be adding another task
            System.out.print("\nWill you be adding another task description (Y/N)? ");
            responseToAdd = scan.nextLine().toUpperCase();

            // tally task number
            // how many times did the user add a task? 
            taskNumber++;
    
            
        // all while their response isn't N (No)..
        } while (!responseToAdd.equals("N"));

        // notify the user that their tasks has been added to their to-do list
        System.out.println("\nYour tasks has been added and stored to your to do list!");

        // proceed to main menu
        this.menu();
    }

// the viewList() method will be responsible for the user
// to be able to view the contents of their to do list
public void viewList() {
    Scanner scan = new Scanner(System.in);
    File file = new File("MyToDoList.txt");

    // if MyToDoList.txt exists then load the contents 
    // to the File object (file)
    if (file.exists()) {
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                tasks.add(fileScanner.nextLine());
            }

            // otherwise prompt the user to enter a task
            // if there response is yes utilize the addTask() function
            // otherwise navigate back to the main menu
            if (tasks.isEmpty()) {
                System.out.println("\nYour to do list is empty!");
                System.out.print("Would you like to add a task to your to do list? (Y/N): ");
                String userResponse = scan.nextLine().trim();

                if (userResponse.equalsIgnoreCase("Y")) {
                    this.addTask();
                } else {
                    this.menu();
                }

            } else {
                System.out.println("\n====================================");
                System.out.println("         YOUR TO-DO LIST            ");
                System.out.println("====================================");

                // list each task inside of the todo list 
                for (int i = 0; i < tasks.size(); i++) {
                    System.out.println((i + 1) + ". " + tasks.get(i));
                }
                System.out.println("====================================");
            }

            // ask user after viewing the contents inside of the todo list, if they would like to
            // delete a task from their todo list
            System.out.print("Would you like to delete a task from your to do list? (Y/N): ");
            String userResponse = scan.nextLine().trim();

            // if so utilize the instances deleteTask() method
            if (userResponse.equalsIgnoreCase("Y")) {
                this.deleteTask();

            // otherwise prompt them to determine if they would like to navigate back to the main menu 
            // or to terminate the program
            } else {
                System.out.print("Press [M] to return to main menu or any other key to exit: ");
                userResponse = scan.nextLine().trim();

                // if so utilize the instances .menu()
                if (userResponse.equalsIgnoreCase("M")) {
                    this.menu();
                
                // otherwise terminate the program
                } else {
                    this.exitList();
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    } else {
        return;
    }
}

// deleteTask() will be called to delete tasks from the to-do list 
public void deleteTask() {
    // store the to do list .txt file inside of a File object (file) to later be utilized
    File file = new File("MyToDoList.txt");
    Scanner scan = new Scanner(System.in);

    // load the contents of the to do list into the Scanner object (fileScanner) 
    try (Scanner fileScanner = new Scanner(file)) {
        while (fileScanner.hasNextLine()) {
            tasks.add(fileScanner.nextLine());
        }

        // if the array is empty, then its likely that the file MyToDoList.txt is
        // empty as well
        // prompt user if they like to add a task, if so use this.addTask() to utilize the .addTask() method 
        // otherwise navigate back to the main menu using this.menu()
        if (tasks.isEmpty()) {
            System.out.println("\nThere aren't any tasks to delete on your to-do list!");
            System.out.print("Would you like to add a task to your to do list? (Y/N): ");
            String userResponse = scan.nextLine().trim();

            if (userResponse.equalsIgnoreCase("Y")) {
                this.addTask();
            } else {
                this.menu();

            } return;

        // otherwise display the todo list 
        } else {
            System.out.println("\n====================================");
            System.out.println("           YOUR TO-DO LIST            ");
            System.out.println("====================================");

            // display each task in the task array 
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
            System.out.println("====================================");

            // prompt user to enter a task number (as listed 1-etc) to delete a task
            System.out.print("\nEnter number on to do list to delete a task: ");

            // check for any integer inputs out of range of tasks.size() 
            // for now, return to main menu 
            int taskNum = scan.nextInt();
            if (taskNum < 1 || taskNum > tasks.size()) {
                System.out.println("Invalid task number. Please enter a number between 1 and " + tasks.size() + ".");
                this.menu();

                return;
            }

            // since .remove() takes into account of a 0 index being 1
            // its best to remove each task by taskNum - 1
            tasks.remove(taskNum - 1);

            // prompt the user that their task has been deleted from their to do list
            System.out.println("Task " + taskNum + " has been deleted...");

            // update and write current tasks into the to do list .txt to later be
            // displayed using this.viewList()
            try (FileWriter writer = new FileWriter(file, false)) {
                for (String task : tasks) {
                    writer.write(task + "\n");
                }

            } catch (IOException e) {
                e.printStackTrace();
                return;
            }

            // display the updated contents to the user
            this.viewList();
        }

    } catch (IOException e) {
        e.printStackTrace();
        return;
    }
}

    // exitList() - will handle exiting out of the list driver program upon choice
    public void exitList() {
        // notify the user that they're now exiting out of the to do list
        System.out.println("\nExiting ToDoList...\n");
        System.exit(0); // immediately terminates the program
    }
}

        
