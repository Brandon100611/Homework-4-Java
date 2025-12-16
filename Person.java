import java.util.*;

public class Person {

    //This is my new Super class that i created that will be extended from the faculty and student class.
    // This is because they both have most of the same variables.
    public int id;
    public String firstName;
    public String lastName;
    public int numberOfCourses;
    public ArrayList <Building> swipeAccess = new ArrayList<Building>();
    public int numberOfBuildings;

    public int getId() {
        return this.id;
    }

    public int getNumberOfBuildings() {
        return this.numberOfBuildings;
    }

    public int getNumberOfCourses() {
        return this.numberOfCourses;
    }

    public void addSwipeAccess(Building building) {
        // For every time they don't have a swipe access, the number of buildings will be added.
        // array list building
        if(!swipeAccess.contains(building)){
            swipeAccess.add(building);
            numberOfBuildings++;
        }
    }
}