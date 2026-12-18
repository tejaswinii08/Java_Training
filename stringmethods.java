public class stringmethods {
    public static void main(String[] args){
        StringBuilder sb1=new StringBuilder("There is a red");
        sb1.append(" rose.");
        System.out.println(sb1);
        StringBuilder sb2=new StringBuilder("She is a");
        sb2.insert(8," teacher.");
        System.out.println(sb2);
        StringBuilder sb3=new StringBuilder("She is happy.ness");
        sb3.delete(13,17);
        System.out.println(sb3);
        StringBuilder sb4=new StringBuilder("It is rainingg!");
        sb4.deleteCharAt(13);
        System.out.println(sb4);
        StringBuilder sb5=new StringBuilder("My favorite colour is red.");
        sb5.replace(22,25,"blue");
        System.out.println(sb5);
        StringBuilder sb6=new StringBuilder(".tac a si tI");
        sb6.reverse();
        System.out.println(sb6);
        StringBuilder sb7=new StringBuilder("Hippopotamus");
        System.out.println(sb7.length());
        StringBuilder sb8=new StringBuilder("She is a Studant.");
        sb8.setCharAt(13,'e');
        System.out.println(sb8);
        StringBuilder sb9=new StringBuilder("Welcome to Java programming!");
        System.out.println(sb9.capacity());
    }
}
