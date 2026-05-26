package schoolManagementSystem; //Tesfahun_Mekbib_1093896

import java.util.ArrayList;

public class Courses {
    private String courseName;
    private String classNumber;
    private int creditHours;
    private String schedule;
    private int gradeLevel;
    private ArrayList<StudentsCenter> roster;
    private Teachers assignedTeacher;

    public Courses(String courseName, String classNumber, int creditHours, String schedule, int gradeLevel) {
        this.courseName = courseName;
        this.classNumber = classNumber;
        this.creditHours = creditHours;
        this.schedule = schedule;
        this.gradeLevel = gradeLevel;
        this.roster = new ArrayList<>();
        this.assignedTeacher = null;
    }

    public Teachers getAssignedTeacher() {
        return assignedTeacher;
    }

    public void setAssignedTeacher(Teachers assignedTeacher) {
        this.assignedTeacher = assignedTeacher;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getClassNumber() {
        return classNumber;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getSchedule() {
        return schedule;
    }

    public int getGradeLevel() {
        return gradeLevel;
    }

    public void addStudentToRoster(StudentsCenter student) {
        if (!isStudentRegistered(student)) {
            roster.add(student);
        }
    }

    public void removeStudentFromRoster(StudentsCenter student) {
        roster.remove(student);
    }

    public ArrayList<StudentsCenter> getRoster() {
        return roster;
    }

    public boolean isStudentRegistered(StudentsCenter student) {
        return roster.contains(student);
    }

    public String getCourseInfo() {
        return courseName + " (" + classNumber + "), " + creditHours + " credits, " + schedule;
    }
}
