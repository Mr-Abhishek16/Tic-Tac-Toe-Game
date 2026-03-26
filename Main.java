import java.util.Random;
import java.util.Scanner;

/******************** TIC TAC TOE CLASS ********************/
class TicTacToe {

    static char[][] board = new char[3][3];

    static void initBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    static void displayBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == ' ';
    }

    static void placeMark(int row, int col, char mark) {
        board[row][col] = mark;
    }

    static boolean checkWin() {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2])
                return true;

            if (board[0][i] != ' ' &&
                board[0][i] == board[1][i] &&
                board[1][i] == board[2][i])
                return true;
        }

        if (board[0][0] != ' ' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2])
            return true;

        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0])
            return true;

        return false;
    }

    static boolean checkDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;

        return true;
    }
}

/******************** PLAYER ABSTRACT CLASS ********************/
abstract class Player {

    String name;
    char mark;

    Player(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    abstract void makeMove();
}

/******************** HUMAN PLAYER ********************/
class HumanPlayer extends Player {

    Scanner sc;

    HumanPlayer(String name, char mark, Scanner sc) {
        super(name, mark);
        this.sc = sc;
    }

    void makeMove() {

        int row, col;

        while (true) {

            System.out.print(name + " enter row and column (0-2): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.next();
                continue;
            }

            row = sc.nextInt();

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.next();
                continue;
            }

            col = sc.nextInt();

            if (TicTacToe.isValidMove(row, col)) {
                TicTacToe.placeMark(row, col, mark);
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }
}

/******************** AI PLAYER ********************/
class AIPlayer extends Player {

    Random rand = new Random();

    AIPlayer(String name, char mark) {
        super(name, mark);
    }

    void makeMove() {

        int row, col;

        do {
            row = rand.nextInt(3);
            col = rand.nextInt(3);
        } while (!TicTacToe.isValidMove(row, col));

        TicTacToe.placeMark(row, col, mark);

        System.out.println(name + " placed " + mark + " at (" + row + "," + col + ")");
    }
}

/******************** MAIN CLASS ********************/
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TicTacToe.initBoard();

        System.out.println("1. Human vs Human");
        System.out.println("2. Human vs AI");

        int mode;

        while (true) {

            System.out.print("Select Mode (1 or 2): ");

            if (sc.hasNextInt()) {

                mode = sc.nextInt();

                if (mode == 1 || mode == 2) {
                    break;
                } else {
                    System.out.println("Please enter 1 or 2 only.");
                }

            } else {
                System.out.println("Invalid input! Enter number 1 or 2.");
                sc.next();
            }
        }

        Player p1 = new HumanPlayer("Player 1", 'X', sc);
        Player p2;

        if (mode == 1)
            p2 = new HumanPlayer("Player 2", 'O', sc);
        else
            p2 = new AIPlayer("Computer", 'O');

        Player current = p1;

        while (true) {

            TicTacToe.displayBoard();

            System.out.println(current.name + " turn");

            current.makeMove();

            if (TicTacToe.checkWin()) {
                TicTacToe.displayBoard();
                System.out.println(current.name + " WINS!");
                break;
            }

            if (TicTacToe.checkDraw()) {
                TicTacToe.displayBoard();
                System.out.println("Game Draw!");
                break;
            }

            current = (current == p1) ? p2 : p1;
        }

        sc.close();
    }
}