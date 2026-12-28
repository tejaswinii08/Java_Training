abstract class Animal{
    abstract void sound();
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog barks.");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat meows.");
    }
}
public class animalabstarct{
    public static void main(String[] args){
        Dog d=new Dog();
        Cat c=new Cat();
        d.sound();
        c.sound();
    }
}