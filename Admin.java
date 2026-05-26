package schoolManagementSystem; //Tesfahun_Mekbib_1093896

import java.util.ArrayList;

public class Admin {
    public static void manageCourses(ArrayList<Courses> courses) {
        System.out.println("\nAvailable courses yet!\n");
       
        for (Courses course : courses) {
            System.out.println(course.getCourseName() + " (" + course.getClassNumber() + ") - " + course.getSchedule());
        }
    }

    public static void manageStudents(ArrayList<StudentsCenter> students) {
        System.out.println("\nManage Students:");

        // options for managing students
        System.out.println("1. View all students");
        System.out.println("2. Register student for a course");
        System.out.println("3. Drop student from a course");
        System.out.println("0. Exit");
        int choice = MainClass.scanner.nextInt();
        MainClass.scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
             
                for (StudentsCenter student : students) {
                    System.out.println(student.getRegistrationData().getFullName() + " - " + student.getRegistrationData().getEmail());
                }
                break;
            case 2:
            
                System.out.print("Enter Student's Email: ");
                String studentEmail = MainClass.scanner.nextLine();
                StudentsCenter student = findStudentByEmail(studentEmail);
                if (student != null) {
                    System.out.print("Enter Course Name to register: ");
                    String courseName = MainClass.scanner.nextLine();
                    Courses course = findCourseByName(courseName);
                    if (course != null) {
                        assignStudentToCourse(student, course);
                    }
                }
                break;
            case 3:
             
                System.out.print("Enter Student's Email: ");
                studentEmail = MainClass.scanner.nextLine();
                student = findStudentByEmail(studentEmail);
                if (student != null) {
                    System.out.print("Enter Course Name to drop: ");
                   String courseName = MainClass.scanner.nextLine();
                    Courses dropCourse = findCourseByName(courseName);
                    if (dropCourse != null) {
                        removeStudentFromCourse(student, dropCourse);
                    }
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void manageTeachers(ArrayList<Teachers> teachers) {
        System.out.println("\nManage Teachers:");

        
        System.out.println("1. View all teachers");
        System.out.println("2. Assign teacher to a course");
        System.out.println("0. Exit");
        int choice = MainClass.scanner.nextInt();
        MainClass.scanner.nextLine(); 

        switch (choice) {
            case 1:
             
                for (Teachers teacher : teachers) {
                    System.out.println(teacher.getRegistrationData().getFullName() + " - " + teacher.getRegistrationData().getEmail());
                }
                break;
            case 2:
              
                System.out.print("Enter Teacher's Email: ");
                String teacherEmail = MainClass.scanner.nextLine();
                Teachers teacher = findTeacherByEmail(teacherEmail);
                if (teacher != null) {
                    System.out.print("Enter Course Name to assign: ");
                    String courseName = MainClass.scanner.nextLine();
                    Courses course = findCourseByName(courseName);
                    if (course != null) {
                        assignTeacherToCourse(teacher, course);
                    }
                }
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private static StudentsCenter findStudentByEmail(String email) {
        for (StudentsCenter student : MainClass.students) {
            if (student.getRegistrationData().getEmail().equals(email)) {
                return student;
            }
        }
        return null;
    }

    private static Teachers findTeacherByEmail(String email) {
        for (Teachers teacher : MainClass.teachers) {
            if (teacher.getRegistrationData().getEmail().equals(email)) {
                return teacher;
            }
        }
        return null;
    }

    private static Courses findCourseByName(String courseName) {
        for (Courses course : MainClass.courses) {
            if (course.getCourseName().equalsIgnoreCase(courseName)) {
                return course;
            }
        }
        return null;
    }

    private static void assignStudentToCourse(StudentsCenter student, Courses course) {
        course.addStudentToRoster(student);
        System.out.println(student.getRegistrationData().getFullName() + " has been registered for " + course.getCourseName());
    }

    private static void removeStudentFromCourse(StudentsCenter student, Courses course) {
        course.removeStudentFromRoster(student);
        System.out.println(student.getRegistrationData().getFullName() + " has been removed from " + course.getCourseName());
    }

    private static void assignTeacherToCourse(Teachers teacher, Courses course) {
        course.setAssignedTeacher(teacher);
        System.out.println(teacher.getRegistrationData().getFullName() + " has been assigned to " + course.getCourseName());
    }
}
