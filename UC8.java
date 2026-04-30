import java.util.Scanner;

public class UC8 {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // UC8: Continuous game loop
        while (!gameOver) {
            printBoard();

            if (isHumanTurn) {
                System.out.println("Human's Turn:");
                System.out.print("Enter row (0-2): ");
                int row = scanner.nextInt();
                System.out.print("Enter col (0-2): ");
                int col = scanner.nextInt();

                // Logic for UC5 & UC6 (Validation and Placement)
                board[row][col] = 'X'; 
                
                // Toggle turn to Computer
                isHumanTurn = false; 
            } else {
                System.out.println("Computer's Turn:");
                // Logic for UC7 (Random Computer Move)
                
                // Toggle turn back to Human
                isHumanTurn = true; 
            }
            
            // Check for game over conditions here
        }
        scanner.close();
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
