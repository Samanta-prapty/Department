abstract class University {

    private String uniName;
    private int uniEIIN;

    public University(String uniName, int uniEIIN) {
        this.uniName = uniName;
        this.uniEIIN = uniEIIN;
    }

    public String getUniName() {
        return uniName;
    }

    public void setUniName(String uniName) {
        this.uniName = uniName;
    }

    public int getUniEIIN() {
        return uniEIIN;
    }

    public void setUniEIIN(int uniEIIN) {
        this.uniEIIN = uniEIIN;
    }

    public abstract void displayUniversityInfo();

    public void showMessage() {
        System.out.println("Welcome to the University");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}