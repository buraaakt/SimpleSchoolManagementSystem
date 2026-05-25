import java.util.ArrayList;

public class Main{
    public static void main(String[] args) {
        Student student = new Student("Burak", 25, 1, "Psychology", 3.21);
        Teacher teacher = new Teacher("Ayşe", 31, 2, "Statistic", "Stat 101");
        Admin admin = new Admin("Çetin", 79, 3, 5);


        /*student.showInfo();
        teacher.showInfo();
        admin.showInfo();

        System.out.println("------------------------");

        student.login();
        teacher.login();
        admin.login();

        System.out.println("------------------------");

        teacher.report();
        admin.report();

        System.out.println("------------------------");

        student.isPassed();

        System.out.println("------------------------");


         */


        ArrayList<Person> people = new ArrayList<>();

        people.add(student);
        people.add(teacher);
        people.add(admin);


        for (Person person : people) {
            person.showInfo();
            if (person instanceof IReportable){
                System.out.println("Bu kişi report edebilir.");
            }
            System.out.println("------------------------------");
        }

    }
}