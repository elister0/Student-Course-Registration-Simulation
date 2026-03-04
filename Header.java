/**
 * Header class for the doubly linked list of courses.
 *
 * This class maintains global summary information about:
 * - Total number of courses
 * - Total number of students across all courses
 * - Pointer to the first course node (head)
 * - Pointer to the last course node (tail)
 *
 * The Header acts as the entry point to the entire data structure.
 */
class Header {

    /**
     * Number of courses currently stored
     * in the doubly linked list.
     */
    int courseCount;

    /**
     * Total number of students enrolled
     * across all courses.
     */
    int totalStudentCount;

    /**
     * Pointer to the first node in the
     * doubly linked list of courses.
     */
    CourseNode head;

    /**
     * Pointer to the last node in the
     * doubly linked list of courses.
     */
    CourseNode tail;

    /**
     * Default constructor.
     *
     * Initializes an empty doubly linked list:
     * - courseCount = 0
     * - totalStudentCount = 0
     * - head = null
     * - tail = null
     */
    public Header() {
        this.courseCount = 0;
        this.totalStudentCount = 0;
        this.head = null;
        this.tail = null;
    }
}