import java.util.*;
import java.io.*;

public class Portal {
    private Course[] courses;
    private Student[] students;
    private Faculty[] faculty;
    private Building[] buildings;

    // This is assigning all of the values from the html diagram with 
    // it's current variable that will be used throughout this program.

    public Portal() throws FileNotFoundException {
        loadCourses("courses.txt");
        loadFaculty("faculty.txt");
        loadStudents("students.txt");
        loadBuildings("buildings.txt");
    }

    public static void main(String[] args) throws FileNotFoundException {
    // This calls the portal file to be run first and then checks to see what the user inputs.
    // depending on the choice, the schedule and swipe access will be shown.
        Portal p = new Portal();
        p.setupSwipeAccess();

        if (args.length == 0) {
            System.out.println("WARNING: You need to provide input arguments to access the various tools of Portal");
        }
        
        String flag = args[0];
        if (flag.equals("-c")) {
            String dept = args[1];
            String code = args[2];
            Course course = p.findCourse(dept, code);
            if (course == null) {
                System.out.printf("Sorry, %s %s is not a current course in Portal.\n", dept, code);
            }
            else {
                course.printRoster();
            }
        }
        else if (flag.equals("-s")) {
            String name = args[1];
            Student student = p.findStudent(name);
            if (student == null) {
                System.out.printf("Sorry, %s is not a current student in Portal.\n", name);
            }
            else {
                student.printSchedule();
                student.printSwipeAccess();
            }
        }
        else if (flag.equals("-f")) {
            String name = args[1];
            Faculty faculty = p.findFaculty(name);
            if (faculty == null) {
                System.out.printf("Sorry, %s is not a current faculty in Portal.\n", name);
            }
            else {
                faculty.printSchedule();
                faculty.printSwipeAccess();
            }

        }
        else if (flag.equals("-b")) {
            String name = args[1];
            Building building = p.findBuilding(name);
            if (building == null) {
                System.out.printf("Sorry, %s is not a current building in Portal.\n", name);
            }
            else {
                building.printSchedule();
                building.printSwipeAccess();
            }

        }
    }

    private Course findCourse(String dept, String code) {
        // This finds the courses, faculty, students, and buildings depending on if it relates to the given input.
        /* Locate a particular course using the department and code identifiers. */
        if (this.courses == null) {
            return null;
        }

        for (int i = 0; i < this.courses.length; i++) {
            if (this.courses[i].getCourseId().equals(dept + " " + code)) {
                return this.courses[i];
            }
        }
        return null;  // if we made it this far, the course does not exist
    }

    private Faculty findFaculty(String lastName) {
        /* Locate a particular professor by last name. */
        if (this.faculty == null) {
            return null;
        }

        for (int i = 0; i < this.faculty.length; i++) {
            String[] name = this.faculty[i].getName().split(" ");
            if (name[1].equals(lastName)) {
                return this.faculty[i];
            }
        }
        return null;  // if we made it this far, the faculty does not exist
    }

    private Student findStudent(String lastName) {
        /* Locate a particular student by last name. */
        if (this.students == null) {
            return null;
        }

        for (int i = 0; i < this.students.length; i++) {
            String[] name = this.students[i].getName().split(",");
            if (name[0].equals(lastName)) {
                return this.students[i];
            }
        }
        return null;  // if we made it this far, the student does not exist
    }
    
    private Building findBuilding(String name) {
        /* Locate a particular building by name. */
        if (this.buildings == null) {
            return null;
        }

        for (int i = 0; i < this.buildings.length; i++) {
            if (this.buildings[i].getName().equals(name)) {
                return this.buildings[i];
            }
        }
        return null;  // if we made it this far, the building does not exist
    }

    private void loadCourses(String filename) throws FileNotFoundException {
    // This grabs the file name and formats the way it loads into the file.
    // it also calls the array so it doesn't become null.
        File f = new File(filename);
        Scanner in = new Scanner(f);
        int n = in.nextInt();
        in.nextLine(); // needed to ignore the \n

        this.courses = new Course[n];
        for (int i = 0; i < n; i++) {
            String dept = in.next();
            String code = in.next();
            String name = in.nextLine().trim();
            courses[i] = new Course(dept, code, name);
            // System.out.println(this.courses[i].getCourseId());
        }
        in.close();
    }

    private void loadFaculty(String filename) throws FileNotFoundException {
    // This grabs the file name and formats the way it loads into the file.
    // it also calls the array so it doesn't become null.
    // This spaces out the string format and then finds the course based on the index.
        File f = new File(filename);
        Scanner in = new Scanner(f);
        int n = in.nextInt();
        in.nextLine(); // needed to ignore the \n

        this.faculty = new Faculty[n];
        for (int i = 0; i < n; i++) {
            String[] facultyinfo = in.nextLine().trim().split(" ");
            this.faculty[i] = new Faculty(facultyinfo[0], facultyinfo[1]);
            // System.out.println(this.faculty[i].getName());

            for (int j = 2; j < facultyinfo.length; j = j + 2) {
                String dept = facultyinfo[j];
                String code = facultyinfo[j+1];
                Course course = findCourse(dept, code);
                course.addInstructor(this.faculty[i]);
                this.faculty[i].addCourse(course);
            }
        }
        in.close();
    }

    private void loadStudents(String filename) throws FileNotFoundException {
        File f = new File(filename);
        Scanner in = new Scanner(f);
        int n = in.nextInt();
        in.nextLine(); // needed to ignore the \n

        this.students = new Student[n];
        for (int i = 0; i < n; i++) {
            String[] studentinfo = in.nextLine().trim().split(" ");
            this.students[i] = new Student(studentinfo[0], studentinfo[1]);
            // System.out.println(this.students[i].getName());

            for (int j = 2; j < studentinfo.length; j = j + 2) {
                String dept = studentinfo[j];
                String code = studentinfo[j+1];
                Course course = findCourse(dept, code);
                course.addStudent(this.students[i]);
                this.students[i].addCourse(course);
            }
        }
        in.close();
    }
    
    private void loadBuildings(String filename) throws FileNotFoundException {
        File f = new File(filename);
        Scanner in = new Scanner(f);
        int n = in.nextInt();
        in.nextLine(); // needed to ignore the \n

        this.buildings = new Building[n];
        for (int i = 0; i < n; i++) {
            String[] buildinginfo = in.nextLine().trim().split(" ");
            this.buildings[i] = new Building(buildinginfo[0]);
            this.buildings[i].initializeCourses(this.courses.length);
            // initialize Building changed
            this.buildings[i].initializeStudents(this.students.length);
            // System.out.println(this.buildings[i].getName());

            for (int j = 1; j < buildinginfo.length; j = j + 2) {
                String dept = buildinginfo[j];
                String code = buildinginfo[j+1];
                Course course = findCourse(dept, code);
                course.addLocation(this.buildings[i]);
                this.buildings[i].addCourse(course);
            }
        }
        in.close();
    }

    public void setupSwipeAccess() {
    // This finds what the user inputs and figures out for the given index for each variable.
    // then it gives that value a swipe access.
        for (int i = 0; i < buildings.length; i++) {
            Building building = buildings[i];
            for (int j = 0; j < building.getNumberOfCourses(); j++) {
                Course course = building.getCourses()[j];
                Faculty instructor = course.getInstructor();
                building.addSwipeAccess(instructor);
                instructor.addSwipeAccess(building);
                for (int k = 0; k < course.getNumberOfStudents(); k++) {
                    Student student = course.getStudents()[k];
                    building.addSwipeAccess(student);
                    student.addSwipeAccess(building);
                }
            }
        }
    }
}