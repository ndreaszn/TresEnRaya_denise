import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String player1Symbol = "X";
        String player2Symbol = "O";

        System.out.println("------------------");
        System.out.println("  TRES EN RAYA");
        System.out.println("------------------");
        System.out.println("1. Jugar");
        System.out.println("2. Configuración");
        System.out.println("3. Salir");

        int option = sc.nextInt();

        switch (option) {
            case 1:
                playGame(sc, player1Symbol, player2Symbol);
                break;
            case 2:
                String[] newSymbols = configGame(sc, player1Symbol, player2Symbol);
                player1Symbol = newSymbols[0];
                player2Symbol = newSymbols[1];
                break;
            case 3:
                // show score and exit
            default:
                System.out.println("Invalid option!");
        }
    }

    public static void playGame(Scanner sc, String player1Symbol, String player2Symbol) {
        Random random = new Random();
        int choice = random.nextInt(2);
        String turn = "";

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
            System.out.println("-------------");
            for (int i = 0; i < 3; i++) {
                System.out.println("| ");
                for (int j = 0; j < 3; j++) {
                    System.out.println(board[i][j] + " | ");
                }
                System.out.println("-------------");
            }

            String symbol = "";
            if (turn.equalsIgnoreCase("player1")) {
                symbol = player1Symbol;
            } else if (turn.equalsIgnoreCase("player2")) {
                symbol = player2Symbol;
            }
            System.out.println("Enter position (1-9): ");

            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Choose between 1-9.");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (board[row][col].equals(player1Symbol) || board[row][col].equals(player2Symbol)) {
                System.out.println("Position already taken! Choose another.");
                continue;
            }

            board[row][col] = symbol;
            moves++;

            if (checkWinner(board, symbol)) {
                System.out.println("-------------");
                for (int i = 0; i < 3; i++) {
                    System.out.println("| ");
                    for (int j = 0; j < 3; j++) {
                        System.out.println(board[i][j] + " | ");
                    }
                    System.out.println("-------------");
                }
                System.out.println("Winner: " + turn);
                gameWon = true;
            } else if (moves == 9) {
                System.out.println("-------------");
                for (int i = 0; i < 3; i++) {
                    System.out.print("| ");
                    for (int j = 0; j < 3; j++) {
                        System.out.print(board[i][j] + " | ");
                    }
                    System.out.println("-------------");
                }
                System.out.println("Tie!");

            } else {
                if (turn.equalsIgnoreCase("player1")) {
                    turn = "player2";
                } else if (turn.equalsIgnoreCase("player2")) {
                    turn = "player1";
                }
            }
        }
    }

    public static boolean checkWinner(String[][] board, String symbol) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0].equals(symbol) && board[i][1].equals(symbol) && board[i][2].equals(symbol)) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j].equals(symbol) && board[1][j].equals(symbol) && board[2][j].equals(symbol)) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0].equals(symbol) && board[1][1].equals(symbol) && board[2][2].equals(symbol)) {
            return true;
        }
        if (board[0][2].equals(symbol) && board[1][1].equals(symbol) && board[2][0].equals(symbol)) {
            return true;
        }

        return false;
    }

    public static String[] configGame(Scanner sc, String player1Symbol, String player2Symbol) {
        sc.nextLine();
        System.out.println("------------");
        System.out.println("  CONFIG");
        System.out.println("------------");

        System.out.println("Player 1 symbol (current: " + player1Symbol + "): ");
        String newSymbol1 = sc.next();
        if (!newSymbol1.isEmpty()) {
            player1Symbol = newSymbol1;
        }

        System.out.println("Player 2 symbol (current: " + player2Symbol + "): ");
        String newSymbol2 = sc.next();
        if (!newSymbol2.isEmpty()) {
            player2Symbol = newSymbol2;
        }

        return new String[] {player1Symbol, player2Symbol};
    }
}