import java.util.Scanner;
public class guessword {
    static Scanner sc = new Scanner(System.in);
    static String secretWord = "JAVA";
    static void displayWelcome(){
        System.out.println("Welcome to gussing word");
        System.out.println("Guess the secret word");
        System.out.println("You have 3 attempt");
    }
    static boolean checkGuess(String guess){
        if(guess.equalsIgnoreCase(secretWord)){
            return true;
        }
        else{
            return false;
        }
    }
    static void displayhint(int attempt){
        if(attempt == 1){
            System.out.println("Hint 1 : it is a programming language");
        }
        else if (attempt == 2){
            System.out.println("Hint 2 : it has 4 letters");
        }
        else if(attempt == 3){
            System.out.println("Hint 3 : 1st letter starts with j");
        }
    }
    static void startGame(){
        int attempt = 3;
        boolean won = false;
        for (int i = 1; i <= attempt; i++){
            displayhint(i);
            System.out.println("Enter your guess : ");
            String guess = sc.nextLine();
            if(checkGuess(guess)){
                System.out.println("You won");
                won = true;
                break;
            }
            else{
                System.out.println("Wrong guess");
                System.out.println("attempts : " + (attempt-i));
            }
        }
        if (!won){
            System.out.println("GAME OVER");
            System.out.println("SECRET WORD : " + secretWord);
        }
    }
    public static void main(String[] args){
        displayWelcome();
        startGame();
        sc.close();
    }
}