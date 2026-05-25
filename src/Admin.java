public class Admin extends Person implements ILoginable, IReportable {
    private int authorityLevel;


    public Admin(String name, int age, int id, int authorityLevel) {
        super(name, age, id);
        this.authorityLevel = authorityLevel;
    }

    public int getAuthorityLevel() {
        return authorityLevel;
    }


    @Override
    public boolean login() {
        if (!getName().isEmpty()){
            System.out.println("Admin Login");
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void report() {
        System.out.println("Admin Report");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Authority Level: " + authorityLevel);
    }
}
