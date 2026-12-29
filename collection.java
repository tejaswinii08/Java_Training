import java.util.ArrayList;

public class collection{
    public static void main(String[] args){
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(90);
        marks.add(87);
        marks.add(69);
        marks.add(75);
        System.out.println("Student marks: "+marks);
        System.out.println("Total students count: "+marks.size());
    }
}
