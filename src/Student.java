class Student extends Department {

    private String studentName;
    private int studentId;

    public Student(String uniName, int uniEIIN, String deptName,
                   String studentName, int studentId) {

        super(uniName, uniEIIN, deptName);
        this.studentName = studentName;
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    @Override
    public void displayUniversityInfo() {

        System.out.println("University Name: " + getUniName());
        System.out.println("University EIIN: " + getUniEIIN());
        System.out.println("Department: " + getDeptName());
        System.out.println("Student Name: " + getStudentName());
        System.out.println("Student ID: " + getStudentId());
    }
}