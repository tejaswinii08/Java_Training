public class employeeinheritance {
    int Emp_ID =1;
    String name="Anu";
    double salary=50000.0;
    void displayDetails(){
        System.out.println(Emp_ID);
        System.out.println(name);
        System.out.println(salary);
    }
    public static void main(String[] args){
        Developer d=new Developer();
        Manager m=new Manager();
        d.displayDetails();
        m.displayDetails();
    }

}
class Developer extends employeeinheritance{
}
class Manager extends employeeinheritance{
}

