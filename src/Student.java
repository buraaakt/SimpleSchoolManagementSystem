public class Student extends Person implements ILoginable{
    private String department;
    private double grade;

    public Student(String name, int age, int id, String department, double grade) {
        super(name, age, id);
        this.department = department;
        setGrade(grade);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade >= 0.0 && grade <= 4.0) {
            this.grade = grade;
        }
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Department: " + department);
        System.out.println("Grade: " + grade);
    }

    @Override
    public boolean login() {
        if (!getName().isEmpty()){
            System.out.println("Student Login");
            return true;
        }
        else {
            return false;
        }
    }

    public void isPassed(){
        if (grade < 2.0) {
            System.out.println("Student Didn't Pass");
        }
        else {
            System.out.println("Student Pass");
        }
    }
}
