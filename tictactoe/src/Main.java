import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String player1Symbol = "X";
        String player2Symbol = "O";
        // config juego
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
                    // bucle de rondas hasta que alguien gane
                    while (player1Wins < roundsToWin && player2Wins < roundsToWin) {
                        System.out.println("------ RONDA " + currentRound + " ------");
                        // jugar una partida y guardar el resultado
                        String result = playGame(sc, player1Symbol, player2Symbol, boardSize);
                        // actualizar el marcador según quién ganó
                        if (result.equals("player1")) {
                            player1Wins++;
                        } else if (result.equals("player2")) {
                            player2Wins++;
                        } else if (result.equals("tie")) {
                            ties++;
                        }

                        System.out.println("----- PUNTUACIÓN -----");
                        System.out.println("Jugador 1: " + player1Wins + " victorias");
                        System.out.println("Jugador 2: " + player2Wins + " victorias");
                        System.out.println("Empates: " + ties);
                        System.out.println("---------------------");

                        // verificar si ya hay un ganador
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

                    game = false; // terminar el programa
                    break;
                case 2:
                    // abrir menú de configuración
                    int[] newConfig = configGame(sc, boardSize, roundsToWin);
                    boardSize = newConfig[0];
                    roundsToWin = newConfig[1];
                    break;
                case 3:
                    // salir del juego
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

        // crear el tablero dinámico según el tamaño configurado
        String[][] board = new String[boardSize][boardSize];
        int counter = 1;
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = String.valueOf(counter); // rellenar con números (por ejemplo, si es 3x3 pues 1-9)
                counter++;
            }
        }

        // elegir aleatoriamente quién empieza
        if (choice == 0) {
            turn = "player1";
            System.out.println("\n¡Turno del Jugador 1! [" + player1Symbol + "]");
        } else if (choice == 1) {
            turn = "player2";
            System.out.println("\n¡Turno del Jugador 2! [" + player2Symbol + "]");
        }

        boolean gameWon = false;
        int moves = 0;
        int maxMoves = boardSize * boardSize;

        while (!gameWon && moves < maxMoves) {
            // mostrar el tablero
            System.out.println("-------------");
            for (int i = 0; i < boardSize; i++) {
                System.out.print("| ");
                for (int j = 0; j < boardSize; j++) {
                    System.out.print(board[i][j] + " | ");
                }
                System.out.println("\n-------------");
            }

            // determinar el símbolo del jugador actual
            String symbol = "";
            if (turn.equalsIgnoreCase("player1")) {
                symbol = player1Symbol;
            } else if (turn.equalsIgnoreCase("player2")) {
                symbol = player2Symbol;
            }
            System.out.print("Introduce la posición (1-" + maxMoves + "): ");

            int position = sc.nextInt();

            // validar que la posición sea válida
            if (position < 1 || position > maxMoves) {
                System.out.println("Posición inválida! Elige entre 1-" + maxMoves + ".");
                continue;
            }

            // convertir posición a coords del array
            int row = (position - 1) / boardSize;
            int col = (position - 1) % boardSize;
            // verificar si la casilla ya está ocupada
            if (board[row][col].equals(player1Symbol) || board[row][col].equals(player2Symbol)) {
                System.out.println("Posición ocupada! Elige otra.");
                continue;
            }
            // colocar el símbolo en el tablero
            board[row][col] = symbol;
            moves++;
            // verificar si hay un ganador
            if (checkWinner(board, symbol, boardSize)) {
                // mostrar tablero final
                System.out.println("-------------");
                for (int i = 0; i < boardSize; i++) {
                    System.out.print("| ");
                    for (int j = 0; j < boardSize; j++) {
                        System.out.print(board[i][j] + " | ");
                    }
                    System.out.println("\n-------------");
                }
                System.out.println("\nGanador: " + (turn.equalsIgnoreCase("player1") ? "Jugador 1" : "Jugador 2") + "!");
                gameWon = true;
                return turn;
            } else if (moves == maxMoves) {
                // empate - todas las casillas llenas
                System.out.println("-------------");
                for (int i = 0; i < boardSize; i++) {
                    System.out.print("| ");
                    for (int j = 0; j < boardSize; j++) {
                        System.out.print(board[i][j] + " | ");
                    }
                    System.out.println("\n-------------");
                }
                System.out.println("\n¡Empate! ");
                return "tie";

            } else {
                // cambiar de turno
                if (turn.equalsIgnoreCase("player1")) {
                    turn = "player2";
                    System.out.println("Turno del jugador 2! [" + player2Symbol + "]");
                } else if (turn.equalsIgnoreCase("player2")) {
                    turn = "player1";
                    System.out.println("Turno del jugador 1! [" + player1Symbol + "]");
                }
            }
        }
        return "";
    }

    public static boolean checkWinner(String[][] board, String symbol, int boardSize) {
        // check rows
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

        // check columns
        for (int j = 0; j < boardSize; j++) {
            boolean win = true;
            for (int i = 0; i < boardSize; i++) {
                if (!board[i][j].equals(symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) {
                return true;
            }
        }

        // check diagonal (top-left to bottom-right)
        boolean win = true;
        for (int i = 0; i < boardSize; i++) {
            if (!board[i][i].equals(symbol)) {
                win = false;
                break;
            }
        }
        if (win) {
            return true;
        }

        // check diagonal (top-right to bottom-left)
        win = true;
        for (int i = 0; i < boardSize; i++) {
            if (!board[i][boardSize - 1 - i].equals(symbol)) {
                win = false;
                break;
            }
        }
        if (win) {
            return true;
        }

        return false;
    }

    public static int[] configGame(Scanner sc, int boardSize, int roundsToWin) {
        sc.nextLine();
        System.out.println("\n------------------");
        System.out.println("  CONFIGURACIÓN");
        System.out.println("------------------");

        // config tamaño del tablero
        System.out.print("Tamaño del tablero (actual: " + boardSize + "x" + boardSize + "): ");
        String sizeInput = sc.nextLine().trim();
        if (!sizeInput.isEmpty()) {
            try {
                int newSize = Integer.parseInt(sizeInput);
                if (newSize >= 3 && newSize <= 10) {
                    boardSize = newSize;
                } else {
                    System.out.println("El tamaño debe estar entre 3-10. Manteniendo el tamaño actual.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Manteniendo el tamaño actual.");
            }
        }

        // config rondas para ganar
        System.out.print("Rondas para ganar (actual: " + roundsToWin + "): ");
        String roundsInput = sc.nextLine().trim();
        if (!roundsInput.isEmpty()) {
            try {
                int newRounds = Integer.parseInt(roundsInput);
                if (newRounds >= 1 && newRounds <= 10) {
                    roundsToWin = newRounds;
                } else {
                    System.out.println("Las rondas deben estar entre 1-10. Manteniendo el valor actual.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Manteniendo el valor actual.");
            }
        }

        System.out.println("\n¡Configuración guardada!\n");
        return new int[] {boardSize, roundsToWin}; // devolver la new config
    }
}