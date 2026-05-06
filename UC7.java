import java.util.Random;

/**
 * TicTacToe
 * UC7 allows the computer to make a random valid move
 * by reusing slot conversion and validation logic.
 */
public class UC7 {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static char computerSymbol = 'O';

    /**
     * Entry point of the program. Triggers the computer move.
     */
    public static void main(String[] args) {
        computerMove();
    }

    /**
     * Generates random slot values until a valid move is found,
     * then places the computer symbol on the board.
     */
    static void computerMove() {
        Random random = new Random();
        int row, col;

        do {
            int slot = random.nextInt(9) + 1; // Generate slot 1-9
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;
        } while (board[row][col] != '-'); // Loop until valid

        board[row][col] = computerSymbol;
        System.out.println("Computer placed " + computerSymbol + " at row " + row + ", col " + col);
    }
}
