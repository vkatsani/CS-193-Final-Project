static class Task {
    int difficulty;
    String name;
    String reminder;

    public Task(String name, int difficulty) {
        this.name = name;
        this.difficulty = difficulty;
    }
}

void main() {
    IO.println("----Welcome to Smart Schedule!-----");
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