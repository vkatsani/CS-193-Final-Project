# CS 193 Final Project

This is a Java program that gives a certain number of reminders to complete tasks/events based on their difficulty that the user indicates. 

## The Problem

Sometimes you underestimate the difficulty of a task (like homework or studying), so it takes longer than you intended, causing unnecessary stress and scheduling conflicts. This program is a planner that you can take note of task difficulty in, and the program will give a varying amount of prior reminders to complete the task based on its difficulty level.         

## How It Works

This program begins by posing a main menu with a welcome message, allowing users to select a number that corresponds to each option: add tasks, delete tasks, view tasks or exit the program. If there are any upcoming task reminders, the program will show them as "urgent" when the user first opens the main menu. The user then selects an option. The add tasks option prompts the user for a task name, then a difficulty (1-5) and due date/time. Delete tasks prompts the user for the task name, and then deletes said task. Viewing tasks brings the user to a window that displays all tasks, their difficulty, due date/time, and the amount of reminders left for that task. A counter of tasks remaining is also shown below all tasks. Lastly, the exit option ends the program with a closing message to the user.

<img width="1553" height="1319" alt="CS 193 Flowchart Final" src="https://github.com/user-attachments/assets/32d597d9-6a77-44ee-aa45-6c80918f4e55" />

## Tech Stack

- **Language:** Java
- **Libraries:**  java.io.*, java.util.ArrayList, java.util.Scanner, java.time.LocalDateTime, java.time.format.DateTimeFormatter, java.io.FileWriter, java.io.FileReader


## Roadmap

- [ ] Allow users to check off finished tasks
- [X] Display the number of tasks left
- [ ] Allow users to add task categories

## Author

Veronica Katsanis, https://github.com/vkatsani
