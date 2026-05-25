// SuperClass

public class Person {
    private String name;
    private int age;
    private int id;
    public Person(String name, int age, int id) {
        this.name = name;
        setAge(age);
        this.id = id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if  (age < 0 || age > 100) {
            System.out.println("Invalid age");
        }
        else{
            this.age = age;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
