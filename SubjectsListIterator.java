import java.util.*;
public class SubjectsListIterator{
    public static void main(String[] args){
        ArrayList<String> subjects=new ArrayList<>();
        subjects.add("English");
        subjects.add("Tamil");
        subjects.add("Maths");
        subjects.add("Science");
        subjects.add("Social");
        ListIterator<String> itr=subjects.listIterator();
        while(itr.hasNext()){
           System.out.println(itr.next());
        }
        while(itr.hasPrevious()){
            System.out.println(itr.previous());
        }
    }
}