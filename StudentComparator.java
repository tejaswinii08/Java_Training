import java.util.*;
class Student {
    int id;
    String name;
    int marks;
    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

}
class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.name.compareTo(s2.name);
    }
}
public class StudentComparator {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(101, "Ravi", 85));
        list.add(new Student(102, "Arun", 90));
        list.add(new Student(103, "Kumar", 75));
        list.add(new Student(104, "Bala", 95));
        Collections.sort(list, new NameComparator());
        System.out.println("Students sorted by Name:");
        for (Student s : list) {
            System.out.println("ID: " + s.id +
                    ", Name: " + s.name +
                    ", Marks: " + s.marks);
        }
    }
}



