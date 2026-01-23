import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String player1Symbol = "X";
        String player2Symbol = "O";
        int boardSize = 3;
        int roundsToWin = 3;
        int player1Wins = 0;
        int player2Wins = 0;
        int ties = 0;
        boolean game = true;

        while (game) {

            System.out.println("------------------");
            System.out.println("  TRES EN RAYA");
            System.out.println("------------------");
            System.out.println("1. Jugar");
            System.out.println("2. Configuración");
            System.out.println("3. Salir");

            int option = sc.nextInt();

            switch (option) {
                case 1:
                    int currentRound = 1;
                    while (player1Wins < roundsToWin && player2Wins < roundsToWin) {
                        System.out.println("------ ROUND " + currentRound + " ------");
                        String result = playGame(sc, player1Symbol, player2Symbol, boardSize);
                        if (result.equals("player1")) {
                            player1Wins++;
                        } else if (result.equals("player2")) {
                            player2Wins++;
                        } else if (result.equals("tie")) {
                            ties++;
                        }

                        System.out.println("----- PUNTUACIÓN -----");
                        System.out.println("Player 1: " + player1Wins + " wins");
                        System.out.println("Player 2: " + player2Wins + " wins");
                        System.out.println("Ties: " + ties);
                        System.out.println("---------------------");

                        if (player1Wins >= roundsToWin || player2Wins >= roundsToWin) {
                            break;
                        }
                        currentRound++;
                    }

                    System.out.println("---- PUNTUACIÓN FINAL ----");
                    System.out.println("Jugador 1: " + player1Wins);
                    System.out.println("Jugador 2: " + player2Wins);
                    System.out.println("Empates: " + ties);
                    if (player1Wins > player2Wins) {
                        System.out.println("GANA JUGADOR 1!");
                    } else if (player2Wins > player1Wins) {
                        System.out.println("GANA JUGADOR 2!");
                    }
                    System.out.println("-------------------------");

                    game = false;
                    break;
                case 2:
                    int[] newConfig = configGame(sc, boardSize, roundsToWin);
                    boardSize = newConfig[0];
                    roundsToWin = newConfig[1];
                    break;
                case 3:
                    System.out.println("Gracias por jugar!");
                    game = false;
                    break;
                default:
                    System.out.println("Opción inválida!");
            }
        }
    }

    public static String playGame(Scanner sc, String player1Symbol, String player2Symbol, int boardSize) {
        Random random = new Random();
        int choice = random.nextInt(2);
        String turn = "";

        String[][] board = new String[boardSize][boardSize];
        int counter = 1;
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = String.valueOf(counter);
                counter++;
            }
        }

        if (choice == 0) {
            turn = "player1";
            System.out.println("\nPlayer1's turn! [" + player1Symbol + "]");
        } else if (choice == 1) {
            turn = "player2";
            System.out.println("\nPlayer2's turn! [" + player2Symbol + "]");
        }

        boolean gameWon = false;
        int moves = 0;
        int maxMoves = boardSize * boardSize;

        while (!gameWon && moves < maxMoves) {
            System.out.println("-------------");
            for (int i = 0; i < boardSize; i++) {
                System.out.print("| ");
                for (int j = 0; j < boardSize; j++) {
                    System.out.print(board[i][j] + " | ");
                }
                System.out.println("\n-------------");
            }

            String symbol = "";
            if (turn.equalsIgnoreCase("player1")) {
                symbol = player1Symbol;
            } else if (turn.equalsIgnoreCase("player2")) {
                symbol = player2Symbol;
            }
            System.out.print("Enter position (1-" + maxMoves + "): ");

            int position = sc.nextInt();

            if (position < 1 || position > maxMoves) {
                System.out.println("Invalid position! Choose between 1-" + maxMoves + ".");
                continue;
            }

            int row = (position - 1) / boardSize;
            int col = (position - 1) % boardSize;

            if (board[row][col].equals(player1Symbol) || board[row][col].equals(player2Symbol)) {
                System.out.println("Position already taken! Choose another.");
                continue;
            }

            board[row][col] = symbol;
            moves++;

            if (checkWinner(board, symbol, boardSize)) {
                System.out.println("-------------");
                for (int i = 0; i < boardSize; i++) {
                    System.out.print("| ");
                    for (int j = 0; j < boardSize; j++) {
                        System.out.print(board[i][j] + " | ");
                    }
                    System.out.println("\n-------------");
                }
                System.out.println("\n🎉 Winner: " + turn + " 🎉");
                gameWon = true;
                return turn;
            } else if (moves == maxMoves) {
                System.out.println("-------------");
                for (int i = 0; i < boardSize; i++) {
                    System.out.print("| ");
                    for (int j = 0; j < boardSize; j++) {
                        System.out.print(board[i][j] + " | ");
                    }
                    System.out.println("\n-------------");
                }
                System.out.println("\n🤝 Tie! 🤝");
                return "tie";

            } else {
                if (turn.equalsIgnoreCase("player1")) {
                    turn = "player2";
                } else if (turn.equalsIgnoreCase("player2")) {
                    turn = "player1";
                }
                System.out.println("\n" + turn + "'s turn! [" + (turn.equalsIgnoreCase("player1") ? player1Symbol : player2Symbol) + "]");
            }
        }
        return "";
    }

    public static boolean checkWinner(String[][] board, String symbol, int boardSize) {
        // Check rows
        for (int i = 0; i < boardSize; i++) {
            boolean win = true;
            for (int j = 0; j < boardSize; j++) {
                if (!board[i][j].equals(symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Check columns
        for (int j = 0; j < boardSize; j++) {
            boolean win = true;
            for (int i = 0; i < boardSize; i++) {
                if (!board[i][j].equals(symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Check diagonal (top-left to bottom-right)
        boolean win = true;
        for (int i = 0; i < boardSize; i++) {
            if (!board[i][i].equals(symbol)) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Check diagonal (top-right to bottom-left)
        win = true;
        for (int i = 0; i < boardSize; i++) {
            if (!board[i][boardSize - 1 - i].equals(symbol)) {
                win = false;
                break;
            }
        }
        if (win) return true;

        return false;
    }

    public static int[] configGame(Scanner sc, int boardSize, int roundsToWin) {
        sc.nextLine();
        System.out.println("\n------------");
        System.out.println("  CONFIG");
        System.out.println("------------");

        System.out.print("Board size (current: " + boardSize + "x" + boardSize + "): ");
        String sizeInput = sc.nextLine().trim();
        if (!sizeInput.isEmpty()) {
            try {
                int newSize = Integer.parseInt(sizeInput);
                if (newSize >= 3 && newSize <= 10) {
                    boardSize = newSize;
                } else {
                    System.out.println("Board size must be between 3 and 10. Keeping current size.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Keeping current size.");
            }
        }

        System.out.print("Rounds to win (current: " + roundsToWin + "): ");
        String roundsInput = sc.nextLine().trim();
        if (!roundsInput.isEmpty()) {
            try {
                int newRounds = Integer.parseInt(roundsInput);
                if (newRounds >= 1 && newRounds <= 10) {
                    roundsToWin = newRounds;
                } else {
                    System.out.println("Rounds must be between 1 and 10. Keeping current value.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Keeping current value.");
            }
        }

        System.out.println("\nConfiguration saved!\n");
        return new int[] {boardSize, roundsToWin};
    }
}