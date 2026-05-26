package schoolManagementSystem; //Tesfahun_Mekbib_1093896

import java.util.ArrayList;

public class StudentsCenter {
    private int gradeLevel;
    private RegistrationData registrationData;
    private ArrayList<Courses> registeredCourses = new ArrayList<>();

    public StudentsCenter(RegistrationData registrationData) {
        this.registrationData = registrationData;
        this.gradeLevel = registrationData.getGradeLevel();
    }

    public RegistrationData getRegistrationData() {
        return registrationData;
    }

    public void studentMenu() {
        System.out.println("\nStudent Menu");
        System.out.println("1. View Available Courses");
        System.out.println("2. Register for a Course");
        System.out.println("3. View Schedule");
        System.out.println("0. Exit");
        int choice = MainClass.scanner.nextInt();
        MainClass.scanner.nextLine(); 

        switch (choice) {
            case 1:
                viewAvailableCourses();
                break;
            case 2:
                registerForCourse();
                break;
            case 3:
                viewSchedule();
                break;
            case 0:
                System.exit(0);
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void viewAvailableCourses() {
        System.out.println("\nAvailable Courses for you");
        for (Courses course : MainClass.courses) {
            if (course.getGradeLevel() == gradeLevel) {
                System.out.println(course.getCourseName() + " - " + course.getClassNumber());
            }
        }
    }

    private void registerForCourse() {
        System.out.print("\nEnter course name to register: ");
        String courseName = MainClass.scanner.nextLine();
        Courses course = findCourse(courseName);

        if (course != null) {
            if (!course.isStudentRegistered(this)) {
                course.addStudentToRoster(this);
                registeredCourses.add(course);
                System.out.println("Registered for " + course.getCourseName());
            } else {
                System.out.println("You are already registered for this course.");
            }
        } else {
            System.out.println("Course not found!");
        }
    }


    private void viewSchedule() {
        System.out.println("\nYour schedule:");
        for (Courses course : registeredCourses) {
            System.out.println(course.getCourseName() + " - " + course.getSchedule());
        }
    }

    private Courses findCourse(String courseName) {
        for (Courses course : MainClass.courses) {
            if (course.getCourseName().equalsIgnoreCase(courseName)) {
                return course;
            }
        }
        return null;
    }

    public void setGradeLevel(int grade) {
        this.gradeLevel = grade;
    }
}
