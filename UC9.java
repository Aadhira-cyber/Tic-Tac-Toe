import java.util.Scanner;
import java.util.Random;

public class UC9 {

    // UC5/UC6: Board state and Player tracking
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static boolean isHumanTurn = true;
    static boolean gameOver = false;
    static char humanSymbol = 'X';
    static char computerSymbol = 'O';

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Welcome to Tic-Tac-Toe ---");

        // UC8: Continuous Game Loop
        while (!gameOver) {
            printBoard();

            if (isHumanTurn) {
                processHumanTurn(scanner);
                checkGameState(humanSymbol, "Human");
            } else {
                processComputerTurn();
                checkGameState(computerSymbol, "Computer");
            }

            // UC8: Alternate Turns
            if (!gameOver) {
                isHumanTurn = !isHumanTurn;
            }
        }
        scanner.close();
    }

    // UC5 & UC6: Input, Validation, and State Update
    static void processHumanTurn(Scanner scanner) {
        int row, col;
        while (true) {
            System.out.println("Human's Turn (X):");
            System.out.print("Enter row and col (0-2) separated by space: ");
            row = scanner.nextInt();
            col = scanner.nextInt();

            if (isValidMove(row, col)) {
                placeMove(row, col, humanSymbol);
                break;
            }
            System.out.println("Invalid move! Try again.");
        }
    }

    // UC7: Random Computer Move
    static void processComputerTurn() {
        System.out.println("Computer's Turn (O)...");
        Random rand = new Random();
        int row, col;
        do {
            row = rand.nextInt(3);
            col = rand.nextInt(3);
        } while (!isValidMove(row, col));
        
        placeMove(row, col, computerSymbol);
    }

    // UC9: Win Detection Logic
    static boolean hasWon(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) return true;
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) return true;
        }
        return (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
               (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol);
    }

    // Helper: Check for win or draw
    static void checkGameState(char symbol, char[] playerName) {
        if (hasWon(symbol)) {
            printBoard();
            System.out.println(playerName + " wins!");
            gameOver = true;
        } else if (isBoardFull()) {
            printBoard();
            System.out.println("It's a draw!");
            gameOver = true;
        }
    }

    // UC5 Logic: Boundary and Empty Check
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    // UC6 Logic: Array Indexing
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    static boolean isBoardFull() {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == '-') return false;
            }
        }
        return true;
    }

    static void printBoard() {
        System.out.println("\n  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
