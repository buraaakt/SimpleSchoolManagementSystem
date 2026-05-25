public class Teacher extends Person implements ILoginable, IReportable{
    private String branch;
    private String courseName;


    public Teacher(String name, int age, int id, String branch, String courseName) {
        super(name, age, id);
        this.branch = branch;
        this.courseName = courseName;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Branch: " + branch);
    }

    @Override
    public boolean login() {
        if (!getName().isEmpty()){
            System.out.println("Teacher Login");
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void report() {
        System.out.println("Teacher Report");

    }

    public void showCourse() {
        System.out.println("Course Name: " + courseName);
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}
