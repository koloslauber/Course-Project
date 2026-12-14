# Course-Project
# Student Management System

A data management system written in Java using File I/O. The application allows users to view, add, and delete student records stored in a text file.

## Features

- *Show all students:* Reads and displays all stored student records from students.txt.
- *Add a student:* Prompts the user for a student's ID, name, and score, then appends the new record to the file.
- *Delete a student:* Removes a specific student record from the file by their ID.
- *Persistent storage:* Data is saved in CSV-like plain text format (id,name,score) so records remain available between runs.

## Project Structure

- Main.java – Handles the console menu, user input, and file reading/writing operations.
- Student.java – Represents the Student object (id, name, score) and formats data for display and file storage.
- students.txt – Data file where student records are stored (automatically created when adding the first student).

## Data Format

Each line in students.txt represents a single student record separated by commas:

```text
1,John,80
2,Jason,40