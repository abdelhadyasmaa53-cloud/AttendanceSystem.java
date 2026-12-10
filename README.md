Student Attendance System
 - A simple desktop application built with Java Swing to manage student records and track attendance.
 - The project demonstrates the use of HashMap, HashSet, and ActionListener in a graphical user interface.

Features
 - Add students using a unique student ID and name.
 - Assign each student a study level (First, Second, Third, or Fourth Level).
 - Mark a student as present.
 - Prevent duplicate attendance entries for the same student.
 - Search for a student and view their study level and attendance status.
 - Remove a student's attendance record.
 - Display all students, sorted by student ID, with their attendance status.
 - View total, present, and absent student counts.
 - Clear the input fields.

Technologies used
 - Java
 - Java Swing (GUI)
 - HashMap (stores student names and study levels by student ID)
 - HashSet (stores present student IDs without duplicates)
 - TreeSet (sorts student IDs in the report)
 - ActionListener (handles button actions)
   
Data storage
 - Student records and attendance are stored in memory while the application is running.
 - The data is not saved permanently and will be cleared when the application is closed.
