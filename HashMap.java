import java.util.*;
public class HashMap {
    public static void main(String[] args){
        Map<Integer,String> students=new java.util.HashMap<>();
        students.put(101, "ABC");
        students.put(102, "DEF");
        students.put(103, "GHI");
        students.put(104, "JKL");
        System.out.println("Display all student records : ");
        for(Map.Entry<Integer,String> entry: students.entrySet()) {
            System.out.println(entry.getKey()+" = "+entry.getValue());
        }
        System.out.println(students.get(102));
        System.out.println(students.containsKey(103));
        students.put(103,"EEE");
        System.out.println(students.get(103));
    }
}
