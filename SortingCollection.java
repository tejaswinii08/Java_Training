import java.util.*;
public class SortingCollection {
    public static void main(String[] args){
        ArrayList<Integer> marks=new ArrayList<>();
        marks.add(78);
        marks.add(90);
        marks.add(85);
        marks.add(100);
        marks.add(56);
        Collections.sort(marks);
        System.out.println("Ascending order : "+ marks);
        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("Descending order : "+marks);
    }
}
