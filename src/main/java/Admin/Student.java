package Admin;

import java.io.Serializable;
import java.util.Date;

public class Student implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String sectionId;
    private Date dob;  // Date of Birth
    private String password;
    private String sectionName;
    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(String studentId, String firstName, String lastName, String email, String phone, String sectionId, Date dob, String password) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.sectionId = sectionId;
        this.dob = dob;
        this.password = password;
    }

    // Getters and setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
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

    public String getSectionId() {
        return sectionId;
    }

    public void setSectionId(String sectionId) {
        this.sectionId = sectionId;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }
    public void setSectionName(String sectionName) {
    	this.sectionName = sectionName;
    }
    public String getSectionName() {
    	return sectionName;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
