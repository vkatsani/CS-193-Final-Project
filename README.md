# CS 193 Final Project - Smart Schedule

This is a Java program that gives a certain number of reminders to complete tasks/events based on their difficulty that the user indicates. 

## The Problem

Sometimes you underestimate the difficulty of a task (like homework or studying), so it takes longer than you intended, causing unnecessary stress and scheduling conflicts. This program is a planner that you can take note of task difficulty in, and the program will give a varying number of prior reminders to complete the task based on its difficulty level.         

## How It Works

This program begins by posing a main menu with a welcome message, allowing users to select a number that corresponds to each option: add tasks, delete tasks, view tasks or exit the program. If there are any upcoming task reminders, the program will show them as "urgent" when the user first opens the main menu. The user then selects an option. The add tasks option prompts the user for a task name, then a difficulty (1-5) and due date/time. Delete tasks prompts the user for the task name, and then deletes said task. Viewing tasks brings the user to a window that displays all tasks, their difficulty, due date/time, and the amount of reminders left for that task. A counter of tasks remaining is also shown below all tasks. Lastly, the exit option ends the program with a closing message to the user. 

![CS 193 Flowchart Final](<CS 193 Flowchart Final (1).png>)

## Tech Stack

- **Language:** Java
- **Libraries:**  java.io.*, java.util.ArrayList, java.util.Scanner, java.time.LocalDateTime, java.time.format.DateTimeFormatter

## Setup

1. Confirm installation of OpenJDK 25. If not, install using this link: [Install JDK 25](<https://adoptium.net/temurin/releases?link=%23>). Others will likely work, although this has not been tested.
2. Clone the repo using: git clone https://github.com/vkatsani/CS-193-Final-Project
3. From the command prompt, cd into the directory using cd CS-193-Final-Project
4. Then compile the code using: javac \SmartSchedule.java
5. Finally, run the program with: java SmartSchedule

An example input would be this, with the user inputting the name as "Task Test" with a difficulty of 5 
and due date of 12/12/12 at 12:12.
<img width="693" height="497" alt="Screenshot 2026-11-29 202345" src="https://github.com/user-attachments/assets/b9b25861-70d3-4b08-9d9d-323ab22b3779"/>

Here is the output--a complete task list after the user selects "3" to view all tasks. You can see the user's new task, "Task Test", at the bottom of the output. You can also see the number of tasks remaining, which is 4.
<img width="800" height="522" alt="Screenshot 2026-11-29 202433" src="https://github.com/user-attachments/assets/6b4f6e23-51ce-41b5-a8b6-d30f596528f7"/>

## Roadmap

- [ ] Allow users to check off finished tasks
- [x] Display the number of tasks left
- [ ] Allow users to add task categories

## Demo

View a program demo here: [Smart Schedule Demo](<https://www.youtube.com/watch?v=oXzfZhTdJBY>)

## Author

Veronica Katsanis, https://github.com/vkatsani
