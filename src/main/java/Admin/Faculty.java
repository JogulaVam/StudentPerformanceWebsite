package Admin;

public class Faculty {
    private String facultyId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String departmentId;

    // Default constructor
    public Faculty() {}

    // Parameterized constructor
    public Faculty(String facultyId, String firstName, String lastName, String email, String phone, String departmentId) {
        this.facultyId = facultyId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.departmentId = departmentId;
    }

    // Getters and Setters
    public String getFacultyId() {
        return facultyId;
    }

    public void setFacultyId(String facultyId) {
        this.facultyId = facultyId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    @Override
    public String toString() {
        return "Faculty [facultyId=" + facultyId + ", firstName=" + firstName + ", lastName=" + lastName 
                + ", email=" + email + ", phone=" + phone + ", departmentId=" + departmentId + "]";
    }
}
