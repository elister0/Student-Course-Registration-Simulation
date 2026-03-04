/**
 * StudentNode class represents a node in the singly linked list.
 *
 * Each StudentNode stores:
 * - Student name
 * - Student ID
 * - Student email
 * - Student emergency contact address
 * - Pointer to the next student node
 *
 * This class is used within each CourseNode to maintain
 * a list of students enrolled in that course.
 */
class StudentNode {

    /**
     * Full name of the student.
     * Used for alphabetical ordering by first name.
     */
    String studentName;

    /**
     * Unique 7-character student ID.
     */
    String studentID;

    /**
     * Student's email address.
     */
    String email;

    /**
     * Student's emergency contact address.
     */
    String address;

    /**
     * Pointer to the next node in the singly linked list.
     */
    StudentNode next;

    /**
     * Constructor for StudentNode.
     *
     * @param name    Full name of the student
     * @param id      Student ID
     * @param email   Student email address
     * @param address Emergency contact address
     *
     * Initializes:
     * - next pointer to null
     */
    public StudentNode(String name, String id, String email, String address) {
        this.studentName = name;
        this.studentID = id;
        this.email = email;
        this.address = address;
        this.next = null;
    }
}