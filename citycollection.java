import java.util.ArrayList;

public class citycollection {
    public static void main(String[] args){
        ArrayList<String> cities=new ArrayList<>();
        cities.add("Coimbatore");
        cities.add("Chennai");
        cities.add("Madurai");
        cities.add("Trichy");
        cities.add("Salem");
        System.out.println("Cities: "+cities);
        System.out.println("Total cities count: "+cities.size());
    }
}
