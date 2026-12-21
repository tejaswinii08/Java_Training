public class studentparameterized {
    String name;
    int age;

    public studentparameterized(String n,int a) {
        name=n;
        age =a;
    }
    
    void display(){
        System.out.println("Student name: "+name);
        System.out.println("Student age: "+age);
    }
    public static void main(String[] args){
        studentparameterized s1=new studentparameterized("Priya",16);
        studentparameterized s2=new studentparameterized("Pooja",18);
        s1.display();
        s2.display();
    }
}
