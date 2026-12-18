import java.util.Random;
import java.util.Scanner;
public class rockpaperscissor {
    public static void main(String[] args) {
        Random r = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
        System.out.print("Enter your choice: ");
        String user = sc.nextLine().toLowerCase();
        int computer = r.nextInt(3) + 1;
        String computerChoice = "";
        switch (computer) {
            case 1:
                computerChoice = "rock";
                break;
            case 2:
                computerChoice = "paper";
                break;
            case 3:
                computerChoice = "scissors";
                break;
        }
        System.out.println("Your Choice: " + user);
        System.out.println("Computer Choice: " + computerChoice);
        if (!user.equals("rock") &&
            !user.equals("paper") &&
            !user.equals("scissors")) {

            System.out.println("Invalid Choice!");
        }
        else if (user.equals(computerChoice)) {
            System.out.println("Match Draw!");
        }
        else if (
            (user.equalsIgnoreCase("rock") && computerChoice.equalsIgnoreCase("scissors")) ||
            (user.equalsIgnoreCase("paper") && computerChoice.equalsIgnoreCase("rock")) ||
            (user.equalsIgnoreCase("scissors") && computerChoice.equalsIgnoreCase("paper"))
        ) {
            System.out.println("You Win!");
        }
        else {
            System.out.println("Computer Wins!");
        }
        sc.close();
    }
}