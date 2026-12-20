
import java.util.Random;
import java.util.Scanner;

public class tictactoe {

    static char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };

    static char player = 'X';
    static char computer = 'O';

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("WELCOME TO TIC TAC TOE");
        System.out.println("You are X and Computer is O");

        while (true) {

            displayBoard();

            // Player's turn
            System.out.print("Enter your position (1-9): ");
            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Try again.");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (board[row][col] == 'X' || board[row][col] == 'O') {
                System.out.println("Position already occupied! Try again.");
                continue;
            }

            board[row][col] = player;

            if (checkWinner(player)) {
                displayBoard();
                System.out.println("Congratulations! You Win!");
                break;
            }

            if (isDraw()) {
                displayBoard();
                System.out.println("Match Draw!");
                break;
            }

            // Computer's turn
            System.out.println("Computer is playing...");

            int computerPosition;

            while (true) {
                computerPosition = random.nextInt(9) + 1;

                row = (computerPosition - 1) / 3;
                col = (computerPosition - 1) % 3;

                if (board[row][col] != 'X' && board[row][col] != 'O') {
                    board[row][col] = computer;
                    break;
                }
            }

            System.out.println("Computer selected position: " + computerPosition);

            if (checkWinner(computer)) {
                displayBoard();
                System.out.println("Computer Wins! Better luck next time.");
                break;
            }

            if (isDraw()) {
                displayBoard();
                System.out.println("Match Draw!");
                break;
            }
        }

        sc.close();
    }

    // Display board
    static void displayBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " +
                               board[i][1] + " | " + board[i][2]);

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }

        System.out.println();
    }

    // Check winner
    static boolean checkWinner(char symbol) {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == symbol &&
                board[i][1] == symbol &&
                board[i][2] == symbol) {
                return true;
            }

            if (board[0][i] == symbol &&
                board[1][i] == symbol &&
                board[2][i] == symbol) {
                return true;
            }
        }

        if (board[0][0] == symbol &&
            board[1][1] == symbol &&
            board[2][2] == symbol) {
            return true;
        }

        if (board[0][2] == symbol &&
            board[1][1] == symbol &&
            board[2][0] == symbol) {
            return true;
        }

        return false;
    }

    // Check draw
    static boolean isDraw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'X' && board[i][j] != 'O') {
                    return false;
                }
            }
        }

        return true;
    }
}
