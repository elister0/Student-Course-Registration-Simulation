CS3353 – Assignment 02
Student Course Registration System
Name: Emily Lister
Semester: Spring 2026

------------------------------------------------------------
PROGRAM DESCRIPTION
------------------------------------------------------------

This program implements a Student Course Registration System
using linked list data structures.

The system maintains:

1. A doubly linked list of courses.
2. A singly linked list of students within each course.

Each course node contains:
- Course number
- Course name
- Student count
- Pointer to student list
- Previous and next course pointers

Each student node contains:
- Student name
- Student ID
- Email address
- Emergency contact address
- Pointer to next student


------------------------------------------------------------
HOW TO COMPILE
------------------------------------------------------------

Using the command line:

javac Driver.java

This will compile all related class files.


------------------------------------------------------------
HOW TO RUN
------------------------------------------------------------

java Driver

The program will display a menu with the following options:

1. Read the input data
2. Delete a course
3. Insert a new course
4. Delete a student
5. Insert a new student
6. Transfer a student
7. Display course list
8. Display student list
9. Exit


------------------------------------------------------------
INPUT FILE
------------------------------------------------------------

The program reads from:

inputFile.txt

The file must be located in the same directory as the program.

File format per line:

CourseNumber\\tCourseName\\tStudentName\\tStudentID\\tEmail\\tAddress

The first line of the file is treated as a header and skipped.


------------------------------------------------------------
PROGRAM FEATURES
------------------------------------------------------------

- Courses are stored in sorted order by course number.
- Students within each course are stored in sorted order by first name.
- Duplicate course insertion is prevented.
- Course deletion updates total student count.
- Student transfers correctly update counts.
- All list operations maintain pointer integrity.


------------------------------------------------------------
DATA STRUCTURE DESIGN
------------------------------------------------------------

Header:
Maintains global references to:
- Head and tail of course list
- Total number of courses
- Total number of students

CourseNode:
Implements a doubly linked list node.

StudentNode:
Implements a singly linked list node.


------------------------------------------------------------
WORST-CASE TIME COMPLEXITY
------------------------------------------------------------

Most operations run in linear time due to linked list traversal.

Worst case overall complexity:
O(S^2)

This occurs when all students are enrolled in one course
and repeated sorted insertions require full traversal.


------------------------------------------------------------
KNOWN LIMITATIONS
------------------------------------------------------------

- Input file must follow the specified format.
- Program does not use advanced data structures
  such as trees or hash tables.
- Searching operations are linear time.


------------------------------------------------------------
END OF README
------------------------------------------------------------