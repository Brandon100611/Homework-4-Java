public class Course {
    private String dept;
    private String code;
    private String name;
    final static int MAXSTUDENTS = 30;
    private Student[] students = new Student[MAXSTUDENTS];
    private int numberOfStudents;
    private Faculty instructor;
    private Building location;

    // This is assigning all of the values from the html diagram with 
    // it's current variable that will be used throughout this program.

    public Course() {
    // This is just initializing my code's default values. 
        this("CSC", "####", "Test Course");
    }

    public Course(String dept, String code, String name) {
    // This compares the variables used in the public class to the method name so that it can be used.
        this.dept = dept;
        this.code = code;
        this.name = name;
    }

    public String getCourseId() {
    // every getter returns exaclty what the method describes so that way it can return the value.
        return this.dept + " " + this.code;
    }

    public String getName() {
        return this.name;
    }

    public Student[] getStudents() {
        return this.students;
    }

    public int getNumberOfStudents() {
        return this.numberOfStudents;
    }

    public Faculty getInstructor() {
        return this.instructor;
    }

    public Building getLocation() {
        return this.location;
    }

    public void addStudent(Student student) {
    // This increments every student within the array to get the maximum number of students
        students[numberOfStudents] = student;
        numberOfStudents++;
    }

    public void addInstructor(Faculty instructor) {
        this.instructor = instructor;
    }

    public void addLocation(Building location) {
        this.location = location;
    }

    public void printRoster() {
    // This prints out the roster which grab their id, name and the instructor for the roster.
    // it will print out an error if there are no students.
        /* List the students (id, name) who are enrolled in the course */
        if (this.numberOfStudents > 0) {
            System.out.printf("Roster for %s: %s (%s)\n", this.getCourseId(), this.name, this.instructor.getName());
            System.out.println("===============================================================");
            for (int i = 0; i < this.numberOfStudents; i++) {
                System.out.println(this.students[i].getId() + " " + this.students[i].getName());
            }
            System.out.println();
        }
        else {
            System.out.println("EMPTY ROSTER: There are currently no students registered for " + getCourseId());
        }
    }
}