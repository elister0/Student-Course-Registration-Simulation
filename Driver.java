/**
 * Author Name: Emily Lister
 * Email: emily.lister@okstate.edu
 * Date: 02/22/2026
 * Program Description:
 * This program implements a doubly linked list of courses.
 * Each course node contains a singly linked list of students.
 * The program supports reading data from a file, insertion,
 * deletion, transfer operations, and displaying course/student lists.
 */
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Driver class for Assignment 02.
 * Controls menu interaction and manages all operations
 * on the doubly linked list (courses) and singly linked lists (students).
 */
public class Driver {

    // Global header object
    static Header okstate = new Header();
    static boolean dataLoaded = false;

    /**
     * Main method.
     * Displays the menu and processes user input
     * until the user chooses to exit.
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {

            printMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    if (!dataLoaded) {
                        readInputFile();
                        dataLoaded = true;
                    } else {
                        System.out.println("Input file has already been read.");
                    }
                    break;

                case 2:
                    if (checkDataLoaded()) deleteCourse(scanner);
                    break;

                case 3:
                    if (checkDataLoaded()) insertCourse(scanner);
                    break;

                case 4:
                    if (checkDataLoaded()) deleteStudent(scanner);
                    break;

                case 5:
                    if (checkDataLoaded()) insertStudent(scanner);
                    break;

                case 6:
                    if (checkDataLoaded()) transferStudent(scanner);
                    break;

                case 7:
                    if (checkDataLoaded()) displayCourses();
                    break;

                case 8:
                    if (checkDataLoaded()) displayStudents(scanner);
                    break;

                case 9:
                    System.out.println("Program terminated.");
                    System.exit(0);

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // ================= MENU =================

    /**
     * Displays the menu options to the user.
     */
    public static void printMenu() {
        System.out.println("\n========= MENU =========");
        System.out.println("1. Read the input data");
        System.out.println("2. Delete a course");
        System.out.println("3. Insert a new course");
        System.out.println("4. Delete a student");
        System.out.println("5. Insert a new student");
        System.out.println("6. Transfer a student");
        System.out.println("7. Display course list");
        System.out.println("8. Display student list");
        System.out.println("9. Exit");
        System.out.println("========================");
    }

    /**
     * Checks whether the input file has been loaded.
     *
     * @return true if data is loaded, false otherwise
     */
    public static boolean checkDataLoaded() {
        if (!dataLoaded) {
            System.out.println("Please read the input file first (Option 1).");
            return false;
        }
        return true;
    }

    // ================= OPTION 1 =================

    /**
     * Reads data from inputFile.txt.
     * Organizes the data into the doubly linked list (courses)
     * and singly linked lists (students).
     * Worst-case time complexity: O(n*m)
     */
    public static void readInputFile() {

        try {
            BufferedReader br = new BufferedReader(new FileReader("inputFile.txt"));

            // Skip header line
            br.readLine();

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("\\t", 6);

                if (parts.length < 6) {
                    System.out.println("Invalid line format: " + line);
                    continue;
                }

                String courseNumber = parts[0].trim();
                String courseName = parts[1].trim();
                String studentName = parts[2].trim();
                String studentID = parts[3].trim();
                String email = parts[4].trim();
                String address = parts[5].trim();

                CourseNode course = findCourse(courseNumber);

                if (course == null) {
                    insertCourseSorted(courseNumber, courseName);
                    course = findCourse(courseNumber);
                }

                insertStudentSorted(course, studentName, studentID, email, address);
            }

            br.close();

            System.out.println("Input file is read successfully.");
            printSummary();

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // ================= OPTION 2 =================

    /**
     * Deletes a course from the doubly linked list.
     *
     * @param scanner Scanner object for user input
     * Worst-case time complexity: O(n)
     */
    public static void deleteCourse(Scanner scanner) {

        System.out.print("Enter the course number to delete: ");
        String courseNumber = scanner.nextLine();

        CourseNode course = findCourse(courseNumber);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        // Adjust total student count before removing course
        okstate.totalStudentCount -= course.studentCount;

        // Re-link previous and next pointers
        if (course.previous != null)
            course.previous.next = course.next;
        else
            okstate.head = course.next;

        if (course.next != null)
            course.next.previous = course.previous;
        else
            okstate.tail = course.previous;

        okstate.courseCount--;

        printSummary();
    }

    // ================= OPTION 3 =================

    /**
     * Prompts user for new course information
     * and inserts it in sorted order.
     *
     * @param scanner Scanner object for user input
     * Worst-case time complexity: O(n)
     */
    public static void insertCourse(Scanner scanner) {

        System.out.print("Enter the new course number to add: ");
        String courseNumber = scanner.nextLine();

        System.out.print("Enter the new course name for " + courseNumber + ": ");
        String courseName = scanner.nextLine();

        insertCourseSorted(courseNumber, courseName);

        printSummary();
    }

    // ================= OPTION 4 =================

    /**
     * Deletes a student from a specific course.
     *
     * @param scanner Scanner object for user input
     * Worst-case time complexity: O(n + m)
     */
    public static void deleteStudent(Scanner scanner) {

        System.out.print("Enter the student ID number to delete: ");
        String studentID = scanner.nextLine();

        System.out.print("Enter the course number from which the student is to be dropped from: ");
        String courseNumber = scanner.nextLine();

        CourseNode course = findCourse(courseNumber);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        StudentNode current = course.studentList;
        StudentNode previous = null;

        // Traverse singly linked list to locate student
        while (current != null && !current.studentID.equals(studentID)) {
            previous = current;
            current = current.next;
        }

        if (current == null) {
            System.out.println("Student not found.");
            return;
        }

        if (previous == null)
            course.studentList = current.next;
        else
            previous.next = current.next;

        course.studentCount--;
        okstate.totalStudentCount--;

        printSummary();
    }

    // ================= OPTION 5 =================

    /**
     * Inserts a new student into a course
     * in alphabetical order by first name.
     *
     * @param scanner Scanner object for user input
     * Worst-case time complexity: O(m)
     */
    public static void insertStudent(Scanner scanner) {

        System.out.print("Enter the course number the student wants to enroll to: ");
        String courseNumber = scanner.nextLine();

        CourseNode course = findCourse(courseNumber);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.print("Enter the student's name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the student's ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter the student's email: ");
        String email = scanner.nextLine();

        System.out.print("Enter the student's emergency contact address: ");
        String address = scanner.nextLine();

        insertStudentSorted(course, name, id, email, address);

        printSummary();
    }

    // ================= OPTION 6 =================

    /**
     * Transfers a student from one course to another.
     * Removes from first course and inserts into second course.
     *
     * @param scanner Scanner object for user input
     * Worst-case time complexity: O(n + m)
     */
    public static void transferStudent(Scanner scanner) {

        System.out.print("Enter the student's name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the course number the student wants to drop from: ");
        String fromCourseNum = scanner.nextLine();

        System.out.print("Enter the course number the student wants to enroll to: ");
        String toCourseNum = scanner.nextLine();

        CourseNode fromCourse = findCourse(fromCourseNum);
        CourseNode toCourse = findCourse(toCourseNum);

        // Remove student from original course
        if (fromCourse == null || toCourse == null) {
            System.out.println("One of the courses was not found.");
            return;
        }

        StudentNode current = fromCourse.studentList;
        StudentNode previous = null;

        while (current != null &&
                !current.studentName.equals(name)) {

            previous = current;
            current = current.next;
        }

        if (current == null) {
            System.out.println("Student not found.");
            return;
        }

        if (previous == null)
            fromCourse.studentList = current.next;
        else
            previous.next = current.next;

        fromCourse.studentCount--;
        okstate.totalStudentCount--;

        insertStudentSorted(toCourse,
                current.studentName,
                current.studentID,
                current.email,
                current.address);

        printSummary();
    }

    // ================= OPTION 7 =================

    /**
     * Displays all courses in the doubly linked list
     * along with their student counts.
     * Worst-case time complexity: O(n)
     */
    public static void displayCourses() {

        CourseNode current = okstate.head;

        System.out.println("\nThe list of courses registered are as follows:");

        while (current != null) {

            System.out.println("\nCourse Number: " + current.courseNumber);
            System.out.println("Course Name: " + current.courseName);
            System.out.println("Number of students enrolled: " + current.studentCount);

            current = current.next;
        }
    }

    // ================= OPTION 8 =================

    /**
     * Displays all students enrolled in a given course.
     *
     * @param scanner Scanner object for user input
     * Worst-case time complexity: O(m)
     */
    public static void displayStudents(Scanner scanner) {

        System.out.print("Enter the course number: ");
        String courseNumber = scanner.nextLine();

        CourseNode course = findCourse(courseNumber);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        StudentNode current = course.studentList;

        System.out.println("\nThe list of students enrolled in the course "
                + courseNumber + " are as follows:\n");

        System.out.printf("%-12s %-20s %-25s %-30s\n",
                "Student ID", "Student Name", "Email", "Address");

        while (current != null) {
            System.out.printf("%-12s %-20s %-25s %-30s\n",
                    current.studentID,
                    current.studentName,
                    current.email,
                    current.address);

            current = current.next;
        }
    }

    // ================= HELPER METHODS =================

    /**
     * Searches for a course by course number.
     *
     * @param courseNumber the course to search
     * @return CourseNode if found, null otherwise
     * Worst-case time complexity: O(n)
     */
    public static CourseNode findCourse(String courseNumber) {

        CourseNode current = okstate.head;

        while (current != null) {

            if (current.courseNumber.trim().equalsIgnoreCase(courseNumber.trim())) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    /**
     * Displays summary information stored in header.
     */
    public static void printSummary() {

        System.out.println("Summary of the record:");
        System.out.println("Number of courses registered: " + okstate.courseCount);
        System.out.println("Number of total students: " + okstate.totalStudentCount);
    }

    /**
     * Inserts a new course node in alphabetical order
     * by course number into the doubly linked list.
     *
     * @param number course number
     * @param name course name
     * Worst-case time complexity: O(n)
     */
    public static void insertCourseSorted(String number, String name) {

        CourseNode newNode = new CourseNode(number, name);

        if (okstate.head == null) {
            okstate.head = okstate.tail = newNode;
        }
        else if (number.compareTo(okstate.head.courseNumber) < 0) {
            // Insert at head if smaller than first element
            newNode.next = okstate.head;
            okstate.head.previous = newNode;
            okstate.head = newNode;
        }
        else {
            // Traverse to find correct sorted position
            CourseNode current = okstate.head;

            while (current.next != null &&
                    number.compareTo(current.next.courseNumber) > 0) {
                current = current.next;
            }

            newNode.next = current.next;
            newNode.previous = current;

            if (current.next != null)
                current.next.previous = newNode;
            else
                okstate.tail = newNode;

            current.next = newNode;
        }

        okstate.courseCount++;
    }

    /**
     * Inserts a student into the singly linked list
     * of a course in alphabetical order by first name.
     *
     * @param course course node
     * @param name student name
     * @param id student ID
     * @param email student email
     * @param address student address
     * Worst-case time complexity: O(m)
     */
    public static void insertStudentSorted(CourseNode course,
                                           String name,
                                           String id,
                                           String email,
                                           String address) {

        StudentNode newNode = new StudentNode(name, id, email, address);

        // Extract first name for comparison
        String newFirstName = name.split(" ")[0];

        if (course.studentList == null) {
            course.studentList = newNode;
        }
        else {

            StudentNode current = course.studentList;
            StudentNode previous = null;

            // Traverse to find correct sorted position
            while (current != null) {

                String currentFirstName =
                        current.studentName.split(" ")[0];

                if (newFirstName.compareTo(currentFirstName) < 0)
                    break;

                previous = current;
                current = current.next;
            }

            if (previous == null) {
                newNode.next = course.studentList;
                course.studentList = newNode;
            }
            else {
                newNode.next = current;
                previous.next = newNode;
            }
        }

        course.studentCount++;
        okstate.totalStudentCount++;
    }


}