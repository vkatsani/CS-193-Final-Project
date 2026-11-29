public class SmartSchedule {
    private static void addTask() {
        String name = IO.readln("Enter task name: ");

        if (name.isEmpty()) {
            IO.println("ERROR: Please create a name for your task.");
            break;
        }

        int difficulty;
        while (true) {
            String diffInput = IO.readln("Please enter a valid difficulty on a scale of 1-5.");
            if (diffInput.equals("1") || diffInput.equals("2") || diffInput.equals("3") || diffInput.equals("4") || diffInput.equals("5")) {
                difficulty = Integer.parseInt(diffInput);
                break;
            } else {
                IO.println("ERROR: Please enter a valid difficulty on a scale of 1-5.");
            }
        }
    }

    public static void main() {
        IO.println("----Welcome to Smart Schedule!----");
        String input = IO.readln(" ~~Select an option to continue~~\n\n 1) Add a task\n 2) Delete a task\n" +
                " 3) View schedule\n 4) Exit program");

        boolean running = true;
        while (running) {
            if (input.equals("1")) {
                IO.println("Adding task.");
            } else if (input.equals("2")) {
                IO.println("Deleting task.");
            } else if (input.equals("3")) {
                IO.println("Viewing all tasks...");
            } else if (input.equals("4")) {
                IO.println("Exiting program.");
            } else {
                IO.println("ERROR: Please input a number 1-4.");
                running = false;
            }
        }
    }
}

class Task {
    private int difficulty;
    private String name;
    private int reminder = 0;

    public void Task(String name, int difficulty) {
        this.name = name;
        this.difficulty = difficulty;
    }
}
