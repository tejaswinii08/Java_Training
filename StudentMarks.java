public class StudentMarks {
    void calculator(int m1,int m2){
        int total=m1+m2;
        System.out.println("Total Marks: "+total);
    }
    void calculator(int m1,int m2,int m3){
        int total=m1+m2+m3;
        double average=total/3.0;
        System.out.println("Total Marks: "+total);
        System.out.println("Average Marks: "+average);
    }
    public static void main(String[] args){
        StudentMarks s=new StudentMarks();
        s.calculator(78,90);
        s.calculator(85,60,72);
    }
}
