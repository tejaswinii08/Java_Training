import java.util.*;
public class CoursesHashSet {
    public static void main(String[] args){
        HashSet<String> courses=new HashSet<>();
        courses.add("IT");
        courses.add("AI&DS");
        courses.add("EEE");
        courses.add("ECE");
        courses.add("CSE");
        courses.add("MECH");
        courses.add("IT");
        courses.add("ECE");
        System.out.println(courses.contains("CIVIL"));
        System.out.println("Courses available : "+courses);
        courses.remove("CSE");
        System.out.println("Updated course list : "+courses);
        System.out.println("Number of courses : "+courses.size());
    }
}
