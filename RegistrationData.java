package schoolManagementSystem;   //Tesfahun_Mekbib_1093896

public class RegistrationData {
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String password;
    private String role;
    private int gradeLevel; 

    
    public RegistrationData() {
    	
    }
    
    public RegistrationData(String firstName, String middleName, String lastName, String email, String password, String role, int gradeLevel) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.gradeLevel = gradeLevel;
    }

    public String getFullName() {
        return firstName + " " + middleName + " " + lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public int getGradeLevel() {
        return gradeLevel;
    }

    public void setGradeLevel(int gradeLevel) {
        this.gradeLevel = gradeLevel;
    }
}
