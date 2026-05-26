package schoolManagementSystem; //Tesfahun_Mekbib_1093896

import java.util.ArrayList;

public class Teachers {
    private RegistrationData registrationData;
    private ArrayList<Courses> assignedCourses = new ArrayList<>();

    public Teachers(RegistrationData registrationData) {
        this.registrationData = registrationData;
    }

    public RegistrationData getRegistrationData() { return registrationData; }

    public void teacherMenu() {
        System.out.println("\nTeacher Menu");
        System.out.println("1. View Assigned Courses");
        System.out.println("2. View Schedule");
        System.out.println("3. View Roster");
        System.out.println("0. Exit");
        int choice = MainClass.scanner.nextInt();
        MainClass.scanner.nextLine(); 

        switch (choice) {
            case 1:
                viewAssignedCourses();
                break;
            case 2:
                viewSchedule();
                break;
            case 3:
                viewRoster();
                break;
            case 0:
                System.exit(choice);
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void viewAssignedCourses() {
        System.out.println("\nAssigned Courses for you");
        for (Courses course : assignedCourses) {
            System.out.println(course.getCourseName());
        }
    }

    private void viewSchedule() {
    	
        System.out.println("\nSchedule for you " );
        for (Courses course : assignedCourses) {
        	if(assignedCourses.isEmpty()) {
        		System.out.println("You are not assigned yet!");
        	}
            System.out.println(course.getCourseName() + " - " + course.getSchedule());
        }
    }

    private void viewRoster() {
        System.out.println("\nRoster for " + registrationData.getFullName());
        for (Courses course : assignedCourses) {
            System.out.println(course.getCourseName() + " - Students: ");
            for (StudentsCenter student : course.getRoster()) {
                System.out.println(student.getRegistrationData().getFullName());
            }
        }
    }
}
