public class multilevelanimal {
    void eat(){
        System.out.println("The animal is eating.");
    }
    public static void main(String[] args){
        puppy p =new puppy();
        p.eat();
        p.bark();
        p.run();
    }
}
class dog extends multilevelanimal{
    void bark(){
        System.out.println("The dog is barking.");
    }
}
class puppy extends dog{
    void run(){
        System.out.println("The puppy is running.");
    }
}
