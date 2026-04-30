import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];

    static boolean isHumanTurn;
    static boolean gameOver = false;

    static char humanSymbol;
    static char computerSymbol;

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        initializeBoard();
        tossAndAssignSymbols();
        displayTossResult();

        while (!gameOver) {

            printBoard();

            if (isHumanTurn) {
                humanMove();

                if (hasWon(humanSymbol)) {
                    printBoard();
                    System.out.println("Human wins!");
                    gameOver = true;
                }

            } else {
                computerMove();

                if (hasWon(computerSymbol)) {
                    printBoard();
                    System.out.println("Computer wins!");
                    gameOver = true;
                }
            }

            if (!gameOver && isDraw()) {
                printBoard();
                System.out.println("It's a Draw!");
                gameOver = true;
            }

            isHumanTurn = !isHumanTurn;
        }
    }

    // ================= UC1 =================
    static void initializeBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    static void printBoard() {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++)
                System.out.print(board[i][j] + " | ");
            System.out.println();
        }
    }

    // ================= UC2 =================
    static void tossAndAssignSymbols() {
        if (rand.nextInt(2) == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    static void displayTossResult() {
        System.out.println(isHumanTurn ? "Human starts" : "Computer starts");
        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    // ================= UC3 =================
    static int getUserSlot() {
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    // ================= UC4 =================
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    // ================= UC5 =================
    static boolean isValidMove(int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-');
    }

    // ================= UC6 =================
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // ================= HUMAN MOVE =================
    static void humanMove() {
        while (true) {
            int slot = getUserSlot();
            int row = getRowFromSlot(slot);
            int col = getColFromSlot(slot);

            if (isValidMove(row, col)) {
                placeMove(row, col, humanSymbol);
                break;
            } else {
                System.out.println("Invalid move, try again.");
            }
        }
    }

    // ================= UC7 =================
    static void computerMove() {
        while (true) {
            int slot = rand.nextInt(9) + 1;

            int row = getRowFromSlot(slot);
            int col = getColFromSlot(slot);

            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol);
                System.out.println("Computer chose: " + slot);
                break;
            }
        }
    }

    // ================= UC9 =================
    static boolean hasWon(char symbol) {

        // rows & columns
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;

            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }

        // diagonals
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;

        return false;
    }

    // ================= UC10 =================
    static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return false;

        return true;
    }
}