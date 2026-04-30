import java.util.Random;

public class UC7 {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static char computerSymbol = 'O';

    public static void main(String[] args) {
        computerMove();
        printBoard(); // Helper to see the result
    }

    /**
     * Generates random slot values until a valid move is found,
     * then places the computer symbol on the board.
     */
    static void computerMove() {
        Random rand = new Random();
        int row, col;

        // Keep generating random numbers until an empty spot is found
        do {
            row = rand.nextInt(3); // Random number 0-2
            col = rand.nextInt(3); // Random number 0-2
        } while (!isValidMove(row, col));

        // Use the validated move to update the state
        placeMove(row, col, computerSymbol);
        System.out.println("Computer placed 'O' at: " + row + ", " + col);
    }

    // Reusing UC5 Logic
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    // Reusing UC6 Logic
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    static void printBoard() {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}

