public class Student {
    int ID;
    String name;
    int Age;
    String Departments;
    float Grade;
    Boolean Active_status;

    public void user() {
    }

    public void user(int ID, String name, int Age, String Departments, float Grade, Boolean Active_status) {
        this.ID = ID;
        this.name = name;
        this.Age = Age;
        this.Departments = Departments;
        this.Grade = Grade;
        this.Active_status = Active_status;

    }

    public int getID() {
        return this.ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return this.Age;
    }

    public void setAge(int Age) {
        this.Age = Age;
    }

    public String getDepartments() {
        return this.Departments;
    }

    public void setDepartments(String Departments) {
        this.Departments = Departments;
    }

    public float getGrade() {
        return this.Grade;
    }

    public void setGrade(float Grade) {
        this.Grade = Grade;
    }

    public boolean getActiveStatus() {
        return this.Active_status ;
    }

    public void setActiveStatus(boolean Active_status) {
        this.Active_status = Active_status;
    }


    //    Display student
    public String Display() {

        System.out.println("___________________________________________________________");
        System.out.println("| ID : " + this.ID);
        System.out.println("| name : " + this.name);
        System.out.println("| age : " + this.Age);
        System.out.println("| department : " + this.Departments);
        System.out.println("| grade : " + this.Grade);
        System.out.println("| Active status : " + this.Active_status);
        System.out.println("___________________________________________________________");
        return "";
    }

}
