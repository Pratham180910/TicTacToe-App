import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // UC1
    static char[][] board = new char[3][3];

    // UC2
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {

        // UC1
        initializeBoard();
        printBoard();

        // UC2
        tossAndAssignSymbols();
        displayTossResult();

        // UC3
        int slot = getUserSlot();

        // UC4
        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);

        // UC5
        boolean isValid = isValidMove(row, col);

        System.out.println("Row: " + row);
        System.out.println("Column: " + col);
        System.out.println("Is valid move: " + isValid);
    }

    // ================= UC1 =================

    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    static void printBoard() {
        System.out.println("Tic Tac Toe Board:");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
    }

    // ================= UC2 =================

    static void tossAndAssignSymbols() {
        Random rand = new Random();
        int toss = rand.nextInt(2);

        if (toss == 0) {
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
        System.out.println("\nToss Result:");

        if (isHumanTurn) {
            System.out.println("Human plays first");
        } else {
            System.out.println("Computer plays first");
        }

        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    // ================= UC3 =================

    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter a slot number (1-9): ");
        int slot = scanner.nextInt();

        return slot;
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

        // Check bounds
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}