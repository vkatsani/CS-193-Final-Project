import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SmartSchedule {
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static int taskCount = 0;

    private static void addTask() {
        String name = "";
        int difficulty = 0;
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
            String diffInput = IO.readln("Please enter a task difficulty on a scale of 1-5.");
            if (diffInput.equals("1") || diffInput.equals("2") || diffInput.equals("3") || diffInput.equals("4") || diffInput.equals("5")) {
                difficulty = Integer.parseInt(diffInput);
                running = false;
            } else {
                IO.println("ERROR: Please enter a valid difficulty on a scale of 1-5.");
            }
        }

        running = true;
        while (running) {
            try {
                String input;
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy HH:mm");
                LocalDateTime parsed = LocalDateTime.parse(IO.readln("\nEnter the task's due date and time" +
                        " in this format: mm/dd/yy HH:mm\n"), formatter);
                tasks.add(new Task(name, difficulty, parsed));
                taskCount++;
                running = false;
            }
            catch (Exception e) {
                IO.println("\nFORMAT ERROR: Please enter the due date in the format mm/dd/yy HH:mm");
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
                taskCount--;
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

        IO.println("\nTasks left: " + taskCount);
    }

    public static void main() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy HH:mm");
        readFile();

       // Some test cases to verify function without relying on user input
//        tasks.add(new Task("Test", 1, LocalDateTime.parse("10/31/76 01:34", formatter)));
//        tasks.add(new Task("Test test", 5, LocalDateTime.parse("08/09/88 01:31", formatter)));
//        tasks.add(new Task("Tester test", 2, LocalDateTime.parse("09/20/33 03:09", formatter)));

        IO.println("----Welcome to Smart Schedule!----");
        String input = IO.readln(" ~~Select an option to continue~~\n\n 1) Add a task\n 2) Delete a task\n" +
                " 3) View schedule\n 4) Exit program\n");

        boolean running = true;
        while (running) {
            if (input.equals("1")) {
                IO.println("Adding task.\n");
                addTask();
            } else if (input.equals("2")) {
                IO.println("Deleting task.\n");
                deleteTask();
            } else if (input.equals("3")) {
                IO.println("Viewing all tasks...\n");
                viewSchedule();
            } else if (input.equals("4")) {
                IO.println("Exiting program. Goodbye!\n");
                writeToFile();
                break;
            } else {
                IO.println("ERROR: Please input a number 1-4.");
            }
            input = IO.readln("\n~~Select an option to continue~~\n\n 1) Add a task\n 2) Delete a task\n" +
                    " 3) View schedule\n 4) Exit program\n");
        }
    }

    private static void writeToFile() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy HH:mm");

        try (FileWriter writer = new FileWriter("SmartSchedule.txt")) {
            for (Task task : tasks) {
                writer.write(task.getName() + "," + task.getDifficulty() + "," + task.getReminder() + "," +
                        task.getdueDateTime().format(formatter) + "\n");
            }
        } catch (IOException e) {
            IO.println("ERROR: Unable to write to file.");
        }
    }

    private static void readFile() {
        File file = new File("SmartSchedule.txt");
        try (Scanner scanner = new Scanner (file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] taskRead = line.split(",");

                for (String item : taskRead) {
                    IO.println(item);
                }

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy HH:mm");
                LocalDateTime parsed = LocalDateTime.parse(taskRead[3], formatter);
                tasks.add(new Task(taskRead[0], Integer.parseInt(taskRead[1]), Integer.parseInt(taskRead[2]), parsed));
                taskCount++;
            }
        } catch (IOException e) {
            IO.println("ERROR: Unable to read tasks in file.");
        }
    }
}

class Task {
    private int difficulty;
    private String name;
    private int reminder;
    private LocalDateTime dueDateTime;

    // base constructor
    public Task(String name, int difficulty) {
        this.name = name;
        this.difficulty = difficulty;
        this.reminder = difficulty; // matches reminder with difficulty level to start
    }

    public Task(String name, int difficulty, LocalDateTime dateTime) {
        this.name = name;
        this.difficulty = difficulty;
        this.reminder = difficulty; // matches reminder with difficulty level to start
        this.dueDateTime = dateTime;
    }

    public Task(String name, int difficulty, int reminder, LocalDateTime dateTime) {
        this.name = name;
        this.difficulty = difficulty;
        this.reminder = reminder;
        this.dueDateTime = dateTime;
    }

    // getter for name
    public String getName() {
        return this.name;
    }

    public int getReminder() {
        return this.reminder;
    }

    public int getDifficulty() {
        return this.difficulty;
    }

    public LocalDateTime getdueDateTime() {
        return this.dueDateTime;
    }


    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy HH:mm");
        return "Task Name: " + name + "   Difficulty: " + difficulty + "   Due date/time: " + dueDateTime.format(formatter);
    }
}


