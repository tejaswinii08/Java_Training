import java.util.*;
public class IteratorStudents {
    public static void main(String[] args){
        ArrayList<String> students=new ArrayList<>();
        students.add("Akhil");
        students.add("Bob");
        students.add("Charlie");
        students.add("Daniel");
        Iterator<String> itr=students.iterator();
        while(itr.hasNext()){
            String name=itr.next();
            if(name.equals("Bob")){
                itr.remove();
            }
        }
        System.out.println("Updated students list : "+students);
    }
}
