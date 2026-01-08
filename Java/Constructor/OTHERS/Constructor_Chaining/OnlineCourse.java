// Child class
class OnlineCourse extends Course {
    int duration;   
    String level;

    // Constructor 1: default enrollment
    OnlineCourse() {
        this("Java Programming"); // calls constructor of same class
    }

    // Constructor 2: course name only
    OnlineCourse(String courseName) {
        this(courseName, 6, "Beginner"); // calls another constructor
    }

    // Constructor 3: full details
    OnlineCourse(String courseName, int duration, String level) {
        super(courseName); // calls parent class constructor(Course)
        this.duration = duration;
        this.level = level;
    }

    void display() {
        System.out.println("Course: " + courseName);
        System.out.println("Duration: " + duration + " weeks");
        System.out.println("Level: " + level);
    }
}