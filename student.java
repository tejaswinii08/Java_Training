public class student {
    String name;
    int roll_number;
    double mark;
    void StudentDetails() {
        System.out.println("Name : "+name);
        System.out.println("Roll Number : "+roll_number);
        System.out.println("Marks : "+mark);
    }
    public static void main(String[] args) {
        student s1 =new student();
        s1.name="Priya";
        s1.roll_number=79;
        s1.mark=98.76;
        s1.StudentDetails();
    }

    void display() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
