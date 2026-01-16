import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("------------------");
        System.out.println("  TRES EN RAYA");
        System.out.println("------------------");
        System.out.println("1. Jugar");
        System.out.println("2. Configuración");
        System.out.println("3. Salir");

        int option = sc.nextInt();

        switch (option) {
            case 1:
                playGame();
                break;
            case 2:
                // method configGame
                break;
            case 3:
                // show score and exit
            default:
                System.out.println("Invalid option!");
        }
    }

    public static String playGame() {
        Random random = new Random();
        int choice = random.nextInt(2);
        String turn;

        String player1Symbol = "X";
        String player2Symbol = "O";

        String[][] board = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };

        if (choice == 0) {
            turn = "player1";
            System.out.println("Player1's turn! [" + player1Symbol + "]");
        } else if (choice == 1) {
            turn = "player2";
            System.out.println("Player2's turn! [" + player1Symbol + "]");
        }

        boolean gameWon = false;
        int moves = 0;

        while (!gameWon && moves < 9) {


        }
    }
}