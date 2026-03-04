/**
 * CourseNode class represents a node in the doubly linked list.
 *
 * Each CourseNode stores:
 * - Course information (course number and name)
 * - Number of students enrolled in that course
 * - Pointer to the previous course node
 * - Pointer to the next course node
 * - Pointer to the head of a singly linked list of students
 *
 * This class forms the backbone of the doubly linked list structure.
 */
class CourseNode {

    /**
     * The course number (e.g., CS3353).
     * Used for alphabetical ordering in the doubly linked list.
     */
    String courseNumber;

    /**
     * The full name of the course.
     */
    String courseName;

    /**
     * The number of students currently enrolled in this course.
     */
    int studentCount;

    /**
     * Pointer to the previous node in the doubly linked list.
     */
    CourseNode previous;

    /**
     * Pointer to the next node in the doubly linked list.
     */
    CourseNode next;

    /**
     * Pointer to the head of the singly linked list
     * containing students enrolled in this course.
     */
    StudentNode studentList;

    /**
     * Constructor for CourseNode.
     *
     * @param number The course number
     * @param name The course name
     *
     * Initializes:
     * - studentCount to 0
     * - previous and next pointers to null
     * - studentList to null
     */
    public CourseNode(String number, String name) {
        this.courseNumber = number;
        this.courseName = name;
        this.studentCount = 0;
        this.previous = null;
        this.next = null;
        this.studentList = null;
    }
}