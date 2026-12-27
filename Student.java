public class Student {
    private String studentId;
    private String firstName;
    private String lastName;
    private String academicLevel;

    public Student(String studentId, String firstName, String lastName, String academicLevel) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.academicLevel = academicLevel;
    }

    // Getters and setters for all attributes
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

    public String getAcademicLevel() {
        return academicLevel;
    }

    public void setAcademicLevel(String academicLevel) {
        this.academicLevel = academicLevel;
    }

    @Override
    public String toString() {
        return "ID: " + studentId + ", Name: " + firstName + " " + lastName + ", Level: " + academicLevel;
    }
}
