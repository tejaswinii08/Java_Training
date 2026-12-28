import java.util.Scanner;
public class EmployeeException{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try {
            System.out.println("Enter Employee name: ");
            String name=sc.nextLine();
            if(name.trim().isEmpty()){
                throw new Exception("Invalid Employee Details!");
            }
            try {
                System.out.println("Enter basic salary: ");
                double basicSalary=Double.parseDouble(sc.nextLine());
                System.out.println("Enter bonus: ");
                double bonus=Double.parseDouble(sc.nextLine());
                if(basicSalary<0||bonus<0){
                    throw new Exception("Salary and bonus cannot be negative!");
                }
                double finalSalary=basicSalary+bonus;
                System.out.println("Employee Name: "+name);
                System.out.println("Basic Salary: "+basicSalary);
                System.out.println("Bonus: "+bonus);
                System.out.println("Final Salary: "+finalSalary);
            } catch (NumberFormatException e) {
                System.out.println("Error : Please enter valid values!");
            }
        } catch (Exception e) {
            System.out.println("Employee Error : "+e.getMessage());
        }
        sc.close();
    }
}