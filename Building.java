import java.util.*;

public class Building {
    private String name;
    private Course[] courses;
    private ArrayList <Faculty> instructors = new ArrayList<Faculty>();
    private Student[] students;
    private int numberOfCourses;
    private int numberOfFaculty;
    private int numberOfStudents;

    // This is assigning all of the values from the html diagram with 
    // it's current variable that will be used throughout this program.

    public Building(String name) {
    // This compares the variables used in the public class to the method name so that it can be used.
        this.name = name;
    }

    public String getName() {
    // every getter returns exaclty what the method describes so that way it can return the value.
    return this.name;
    }

    public Course[] getCourses() {
        return this.courses;
    }

    public ArrayList <Faculty> getFaculty() {
        return this.instructors;
    }

    public Student[] getStudents() {
        return this.students;
    }

    public int getNumberOfCourses() {
        return this.numberOfCourses;
    }

    public int getNumberOfFaculty() {
        return this.numberOfFaculty;
    }

    public int getNumberOfStudents() {
        return this.numberOfStudents;
    }

    public void initializeCourses(int n) {
    // These initialize the array for it to be used in the portal class
        this.courses = new Course[n];
    }

    public void initializeStudents(int n) {
        this.students = new Student[n];
    }

    public void addCourse(Course course) {
    // This increments every course within the array to get the maximum number of courses
        courses[numberOfCourses] = course;
        numberOfCourses++;
    }

    public void addSwipeAccess(Student student) {
    // This makes sure that for every student chosen, it checks for it's swipe access.
    // This increments every student within the array to get the maximum number of students 
        if (!hasSwipeAccess(student)) {
            students[numberOfStudents] = student;
            numberOfStudents++;
        }
    }

    public void addSwipeAccess(Faculty instructor) {
    // This makes sure that for every instructor chosen, it checks for it's swipe access.
    // This increments every instructor within the array to get the maximum number of instructor 
        // ArrayList change
        if(!instructors.contains(instructor)){
            instructors.add(instructor);
            numberOfFaculty++;
        }
    }

    // polymorphism
    // I created 2 of my own methods to check to see if they have the ability to
    // obtain a swipeAccess.
    public boolean hasSwipeAccess(Student student){
        for (int i = 0; i < this.numberOfStudents; i++) {
            if (this.students[i] == student) {
                return true;
            }
        }
        return false;
    }
    public boolean hasSwipeAccess(Faculty faculty){
        return instructors.contains(faculty);
    }

    public void printSchedule() {
    // This prints out the schedule for the faculty and makes sure that it grabs their id and name.
        if (numberOfCourses > 0) {
            System.out.printf("Schedule for %s\n", this.getName());
            System.out.println("===============================================================");
            for (int i = 0; i < numberOfCourses; i++) {
                System.out.println(courses[i].getCourseId() + " " + courses[i].getName());
            }
            System.out.println();
        }
        else {
            System.out.println("EMPTY SCHEDULE: There are no current courses in " + this.getName());
        }
    }

    public void printSwipeAccess() {
    // This prints out every building's swipe access and grabs their name and id.
    // This also prints all of the instructors first and then prints all students.
        if (numberOfFaculty > 0 || numberOfStudents > 0) {
            System.out.printf("Swipe Access for %s\n", this.getName());
            System.out.println("===============================================================");
            
            for (int i = 0; i < numberOfFaculty; i++) {
                System.out.println(instructors.get(i).getId() + " " + instructors.get(i).getName());
            }
            
            for (int i = 0; i < numberOfStudents; i++) {
                System.out.println(students[i].getId() + " " + students[i].getName());
            }
            System.out.println();
        }
        else {
            System.out.println("NO ACCESS: There is no current swipe access for " + this.getName());
        }

    }

}