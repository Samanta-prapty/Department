class Department extends University {

    private String deptName;

    public Department(String uniName, int uniEIIN, String deptName) {

        super(uniName, uniEIIN);
        this.deptName = deptName;
    }
    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    @Override
    public void displayUniversityInfo() {

        System.out.println("University Name: " + getUniName());
        System.out.println("University EIIN: " + getUniEIIN());
        System.out.println("Department: " + getDeptName());
    }
}