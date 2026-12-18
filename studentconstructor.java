public class studentconstructor {
    String name;
    int age;

    public studentconstructor(String n,int a) {
        name=n;
        age =a;
    }
    
    void display(){
        System.out.println("Student name: "+name);
        System.out.println("Student age: "+age);
    }
    public static void main(String[] args){
        studentconstructor s1=new studentconstructor("Priya",16);
        studentconstructor s2=new studentconstructor("Pooja",18);
        s1.display();
        s2.display();
    }
}
