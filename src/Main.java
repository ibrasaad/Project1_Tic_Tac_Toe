import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[][] board = {{' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}};

        printBoard(board);

        while (true) {
            playerTurn(board, scanner);
            if (checkgame(board)){
                break;
            }
            printBoard(board);

            computerTurn(board);
            if (checkgame(board)){
                break;
            }
            printBoard(board);
        }
    }


    public static boolean checkgame(char[][] board) {

        if (wincases(board, 'X')) {
            printBoard(board);
            System.out.println("Player wins!");
            return true;
        }

        if (wincases(board, 'O')) {
            printBoard(board);
            System.out.println("Computer wins!");
            return true;
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        printBoard(board);
        System.out.println("The game ended in a tie!");
        return true;
    }


    public static boolean wincases(char[][] board, char ch) {
        if ((board[0][0] == ch && board [0][1] == ch && board [0][2] == ch) ||
                (board[1][0] == ch && board [1][1] == ch && board [1][2] == ch) ||
                (board[2][0] == ch && board [2][1] == ch && board [2][2] == ch) ||

                (board[0][0] == ch && board [1][0] == ch && board [2][0] == ch) ||
                (board[0][1] == ch && board [1][1] == ch && board [2][1] == ch) ||
                (board[0][2] == ch && board [1][2] == ch && board [2][2] == ch) ||

                (board[0][0] ==  ch && board [1][1] == ch && board [2][2] == ch) ||
                (board[0][2] == ch && board [1][1] == ch && board [2][0] == ch) ) {
            return true;
        }
        return false;
    }


    private static void computerTurn(char[][] board) {
        Random rand = new Random();
        int computerMove;
        while (true) {
            computerMove = rand.nextInt(9) + 1;
            if (isValidMove(board, Integer.toString(computerMove))) {
                break;
            }
        }
        System.out.println("Computer chose " + computerMove);
        place(board, Integer.toString(computerMove), 'O');
    }


    public static boolean isValidMove (char[][] board, String position) {
        switch(position) {
            case "1":
                return (board[0][0] == ' ');
            case "2":
                return (board[0][1] == ' ');
            case "3":
                return (board[0][2] == ' ');
            case "4":
                return (board[1][0] == ' ');
            case "5":
                return (board[1][1] == ' ');
            case "6":
                return (board[1][2] == ' ');
            case "7":
                return (board[2][0] == ' ');
            case "8":
                return (board[2][1] == ' ');
            case "9":
                return (board[2][2] == ' ');
            default:
                return false;
        }
    }

    private static void playerTurn(char[][] board, Scanner scanner) {
        String userInput;
        while (true) {
            System.out.println("Where would you like to play? (1-9)");
            userInput = scanner.nextLine();
            if (isValidMove(board, userInput)){
                break;
            } else {
                System.out.println(userInput + " is not a valid move.");
            }
        }
        place(board, userInput, 'X');
    }


    public static void place(char[][] board, String position, char ch) {
        switch(position) {
            case "1":
                board[0][0] = ch;
                break;
            case "2":
                board[0][1] = ch;
                break;
            case "3":
                board[0][2] = ch;
                break;
            case "4":
                board[1][0] = ch;
                break;
            case "5":
                board[1][1] = ch;
                break;
            case "6":
                board[1][2] = ch;
                break;
            case "7":
                board[2][0] = ch;
                break;
            case "8":
                board[2][1] = ch;
                break;
            case "9":
                board[2][2] = ch;
                break;
            default:
                System.out.println(" please enter a valid value");
        }
    }




    private static void printBoard(char[][] board) {
        System.out.println(board[0][0] + "|" +  board[0][1] + "|" +  board[0][2] );
        System.out.println("-+-+-");
        System.out.println(board[1][0] + "|" +  board[1][1] + "|" +  board[1][2] );
        System.out.println("-+-+-");
        System.out.println(board[2][0] + "|" +  board[2][1] + "|" +  board[2][2] );
    }

}
