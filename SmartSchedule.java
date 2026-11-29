import java.io.*;
import java.util.ArrayList;

public class SmartSchedule {
    private static ArrayList<Task> tasks = new ArrayList<>();

    private static void addTask() {
        String name = "";
        int difficulty;
        boolean running = true;
        while (running) {
            name = IO.readln("Enter task name: ");
            if (name.isEmpty()) {
                IO.println("ERROR: Please create a name for your task.");
            }
            else
                running = false;
        }

        running = true;

        while (running) {
            String diffInput = IO.readln("Please enter a valid difficulty on a scale of 1-5.");
            if (diffInput.equals("1") || diffInput.equals("2") || diffInput.equals("3") || diffInput.equals("4") || diffInput.equals("5")) {
                difficulty = Integer.parseInt(diffInput);
                tasks.add(new Task(name, difficulty));
                running = false;
            } else {
                IO.println("ERROR: Please enter a valid difficulty on a scale of 1-5.");
            }
        }
    }

    private static void deleteTask() {
        if (tasks.isEmpty()) {
            IO.println("ERROR: No tasks to delete. Please add a task first.");
        }

        // shows schedule to remind user of current tasks
        viewSchedule();
        String toDelete = IO.readln("\nEnter the task you wish to delete.\n");

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getName().equalsIgnoreCase(toDelete)) {
                tasks.remove(i);
                IO.println("\nTask deleted.");
                break;
            }
        }
    }

    private static void viewSchedule() {
        IO.println("----Your Smart Schedule----");
        if (tasks.isEmpty()) {
            IO.println("Your schedule is currently empty.");
        }

        for (int i = 0; i < tasks.size(); i++) {
            IO.println(tasks.get(i));
        }
    }

    public static void main() {

       // Some test cases to verify function without relying on user input
        tasks.add(new Task("Test", 1));
        tasks.add(new Task("Test test", 5));
        tasks.add(new Task("Tester test", 2));

        IO.println("----Welcome to Smart Schedule!---");
        String input = IO.readln(" ~~Select an option to continue~~\n\n 1) Add a task\n 2) Delete a task\n" +
                " 3) View schedule\n 4) Exit program\n");

        boolean running = true;
        while (running) {
            if (input.equals("1")) {
                IO.println("Added task.\n");
                addTask();
            } else if (input.equals("2")) {
                IO.println("Deleting task.\n");
                deleteTask();
            } else if (input.equals("3")) {
                IO.println("Viewing all tasks...\n");
                viewSchedule();
            } else if (input.equals("4")) {
                IO.println("Exiting program. Goodbye!\n");
                break;
            } else {
                IO.println("ERROR: Please input a number 1-4.");
            }
            input = IO.readln("\n~~Select an option to continue~~\n\n 1) Add a task\n 2) Delete a task\n" +
                    " 3) View schedule\n 4) Exit program\n");
        }
    }
}

class Task {
    private int difficulty;
    private String name;
    private int reminder = 0;  // default to zero since we may not always have reminders

    // base constructor
    public Task(String name, int difficulty) {
        this.name = name;
        this.difficulty = difficulty;
    }

    // getter for namw
    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Task Name: " + name + "   " + "Priority: " + difficulty;
    }
}
