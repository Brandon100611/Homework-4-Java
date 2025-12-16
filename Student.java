import java.util.*;

// inheritance using extends
public class Student extends Person{
    private Course[] courses = new Course[10];


    public Student() {
    // This is just initializing my code's default values. 
    // It is also grabbing a random 7 digit id for the name
        Random rnd = new Random();

        // Randomly choose between two names
        if (rnd.nextBoolean()) {
            this.firstName = "John";
            this.lastName = "Doe";
        }
        else {
            this.firstName = "Jane";
            this.lastName = "Doe";
        }

        // Randomly generate 7-digit ID number
        this.id = 1000000 + rnd.nextInt(9000000);
    }

    // override in a class
    @Override
    public String toString(){
        return this.getName() + "(" + this.getId() + ")";
    }

    public Student(String firstName, String lastName) {
        // This compares the variables used in the public class to the method name so that it can be used.
        // Set student's name
        this.firstName = firstName;
        this.lastName = lastName;
        
        // Randomly generate 7-digit ID number
        Random rnd = new Random();
        this.id = 1000000 + rnd.nextInt(9000000);
    }

    public Student(String firstName, String lastName, int id) {
    // This compares the variables used in the public class to the method name so that it can be used.
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
    }

    public String getName() {
        return this.lastName + ", " + this.firstName;
    }

    public Course[] getCourses() {
        return this.courses;
    }

    public void addCourse(Course course) {
    // This increments every course within the array to get the maximum number of courses
        courses[numberOfCourses] = course;
        numberOfCourses++;
    }

    public void printSchedule() {
    // This prints out the schedule for the student and makes sure that it grabs their id and name.
        if (numberOfCourses > 0) {
            System.out.printf("Schedule for %s (%s)\n", this.getName(), this.getId());
            System.out.println("===============================================================");
            for (int i = 0; i < numberOfCourses; i++) {
                System.out.println(courses[i].getCourseId() + " " + courses[i].getName());
            }
            System.out.println();
        }
        else {
            System.out.println("EMPTY SCHEDULE: There are no current courses for " + this.firstName + " " + this.lastName);
        }
    }

    public void printSwipeAccess() {
        // This prints out the every student's swipe access and grabs their name and id.
        if (numberOfBuildings > 0) {
            System.out.printf("Swipe Access for %s (%s)\n", this.getName(), this.getId());
            System.out.println("===============================================================");
            for (int i = 0; i < numberOfBuildings; i++) {
                System.out.println(swipeAccess.get(i).getName());
            }
            System.out.println();
        }
        else {
            System.out.println("NO ACCESS: There is no current swipe access for " + this.firstName + " " + this.lastName);
        }
    }
}