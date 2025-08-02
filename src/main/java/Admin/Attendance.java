package Admin;

import java.sql.Date;

public class Attendance {
    private String studentId;
    private String subjectId;
    private Date date;
    private String attendanceStatus; // e.g., "Present" or "Absent"

    // Constructors
    public Attendance() {}

    public Attendance(String studentId, String subjectId, Date date, String attendanceStatus) {
        this.studentId = studentId;
        this.subjectId = subjectId;
        this.date = date;
        this.attendanceStatus = attendanceStatus;
    }

    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(String subjectId) {
        this.subjectId = subjectId;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(String attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    @Override
    public String toString() {
        return "Attendance [studentId=" + studentId + ", subjectId=" + subjectId + ", date=" + date + ", attendanceStatus=" + attendanceStatus + "]";
    }
}
