import java.util.*;
import java.util.Scanner;
public class MoviesLinkedHashSet {
    public static void main(String[] args){
        LinkedHashSet<String> movies=new LinkedHashSet<>();
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of movies : ");
        int n=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the movies : ");
        for(int i=0;i<n;i++){
            String name=sc.nextLine();
            movies.add(name);
        }
        System.out.println("Your watchlist : "+movies);
        sc.close();
    }
}
