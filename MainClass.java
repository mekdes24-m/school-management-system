package schoolManagementSystem; //Tesfahun_Mekbib_1093896

import java.util.*;
public class MainClass {
    public static ArrayList<RegistrationData> users = new ArrayList<>();
    public static ArrayList<Courses> courses = new ArrayList<>();
    public static ArrayList<StudentsCenter> students = new ArrayList<>();
    public static ArrayList<Teachers> teachers = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeSampleData(); 

        RegistrationData loggedInUser = null;

        while (true) {
            if (loggedInUser == null) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("0. Exit");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        registerUser();
                        break;
                    case 2:
                        loggedInUser = loginUser();
                        if (loggedInUser != null) {
                            showUserMenu(loggedInUser);
                        }
                        break;
                    case 0:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } else {
                showUserMenu(loggedInUser);
            }
        }
    }

    private static void registerUser() {
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter Middle Name: ");
        String middleName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        System.out.print("Enter Role (Student/Teacher/Admin): ");
        String role = scanner.nextLine();

        int gradeLevel = 0;
        if (role.equalsIgnoreCase("Student")) {
            System.out.print("Enter Grade Level (9-12): ");
            gradeLevel = scanner.nextInt();
            scanner.nextLine(); 
        }

        RegistrationData newUser = new RegistrationData(firstName, middleName, lastName, email, password, role, gradeLevel);
        users.add(newUser);

        if (role.equalsIgnoreCase("Student")) {
            StudentsCenter student = new StudentsCenter(newUser);
            student.setGradeLevel(gradeLevel);
            students.add(student);
        } else if (role.equalsIgnoreCase("Teacher")) {
            Teachers teacher = new Teachers(newUser);
            teachers.add(teacher);
        }

        System.out.println("Registration successful!");
    }

    private static RegistrationData loginUser() {
        System.out.print("\nEnter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        RegistrationData user = findUser(email, password);
        if (user != null) {
            System.out.println("Login successful!");
            return user;
        } else {
            System.out.println("Invalid credentials!");
            return null;
        }
    }

    private static RegistrationData findUser(String email, String password) {
        for (RegistrationData user : users) {
            if (user.getEmail().equalsIgnoreCase(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    private static void showUserMenu(RegistrationData loggedInUser) {
        if (loggedInUser.getRole().equalsIgnoreCase("Student")) {
            StudentsCenter student = findStudentByEmail(loggedInUser.getEmail());
            if (student != null) {
                student.studentMenu();
            } else {
                System.out.println("Student not found.");
            }
        } else if (loggedInUser.getRole().equalsIgnoreCase("Teacher")) {
            Teachers teacher = findTeacherByEmail(loggedInUser.getEmail());
            if (teacher != null) {
                teacher.teacherMenu();
            } else {
                System.out.println("Teacher not found.");
            }
        } else if (loggedInUser.getRole().equalsIgnoreCase("Admin")) {
            adminMenu();
        }
    }

    private static StudentsCenter findStudentByEmail(String email) {
        for (StudentsCenter student : students) {
            if (student.getRegistrationData().getEmail().equalsIgnoreCase(email)) {
                return student;
            }
        }
        return null;
    }

    private static Teachers findTeacherByEmail(String email) {
        for (Teachers teacher : teachers) {
            if (teacher.getRegistrationData().getEmail().equalsIgnoreCase(email)) {
                return teacher;
            }
        }
        return null;
    }

    private static void adminMenu() {
        System.out.println("1. Manage Courses");
        System.out.println("2. Manage Students");
        System.out.println("3. Manage Teachers");
        System.out.println("0. Exit");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                Admin.manageCourses(courses);
                break;
            case 2:
                Admin.manageStudents(students);
                break;
            case 3:
                Admin.manageTeachers(teachers);
                break;
            case 0:
                System.out.println("Exiting the system...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void initializeSampleData() {
        courses.add(new Courses("Math 101", "M101", 3, "Mon, Wed, Fri 9:00-10:30", 9));
        courses.add(new Courses("English Literature", "ENG101", 3, "Mon, Wed, Fri 10:30-12:00", 9));
        courses.add(new Courses("Biology 101", "BIO101", 4, "Tue, Thu 9:00-11:00", 10));
        courses.add(new Courses("Chemistry 101", "CHE101", 4, "Mon, Wed 1:00-3:00", 10));
        courses.add(new Courses("Physics 101", "PHY101", 4, "Tue, Thu 11:00-1:00", 11));
        courses.add(new Courses("World History", "HIS101", 3, "Mon, Fri 2:00-4:00", 11));
        courses.add(new Courses("Advanced Math", "MATH201", 3, "Mon, Wed 1:00-3:00", 12));
        courses.add(new Courses("English Composition", "ENG201", 3, "Tue, Thu 2:00-4:00", 12));
        courses.add(new Courses("Physics 102", "PHY102", 4, "Mon, Wed, Fri 9:00-10:30", 12));
        courses.add(new Courses("Economics", "ECO101", 3, "Tue, Fri 9:00-11:00", 12));
    }
}
