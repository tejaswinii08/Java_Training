import java.util.*;
public class ShoppingList {
    public static void main(String[] args){
        List<String> list=new ArrayList<>();
        list.add("Milk");
        list.add("Bread");
        list.add("Sugar");
        list.add("Bicuits");
        list.add("Oil");
        list.add("Rice");
        System.out.println("Items in the grocery list: "+list);
        list.set(4, "Ghee");
        System.out.println("Items in the grocery list after update: "+list);
        System.out.println(list.contains("Rice"));
        list.remove(4);
        System.out.println("Final list: "+list);
    }
}
