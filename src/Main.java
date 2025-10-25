import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[][] board = {{'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}};

// user choose  either 'x' or 'o' when the user choose 'o' program will be 'x' and if user choose 'x' program will be 'o'
        char player = ' ';
        while (player != 'x' && player != 'o') {
            try {
                System.out.print("Choose what you want to be (x or o): ");
                player = input.next().toLowerCase().charAt(0);
                if (player != 'x' && player != 'o') {
                    throw new IllegalArgumentException("Your choice must be x or o");
                }
            } catch (InputMismatchException e) {
                System.out.println("Your input must be a character");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        char program = ' ';
        if (player == 'x') {
            program = 'o';
        } else {
            program = 'x';
        }

        try {
            System.out.println("choose which option do you prefer: \n1- Play one round \n2- Play 3 rounds and then determine the winner");
            int round = input.nextInt();
            if (round != 1 && round != 2) {
                throw new IllegalArgumentException("Invalid input Enter a number either 1 or 2");
            }
            // only one round
            if (round == 1) {
                boolean gameOver = false;
                while (!gameOver) {
                    displayBoard(board);

                    // user turn
                    int index;
                    while (true) {
                        try {
                            System.out.print("Your turn enter a number (1-9) ");
                            index = input.nextInt();

                            if (index < 1 || index > 9) {
                                throw new IllegalArgumentException("Invalid input Enter a number from 1 to 9");
                            }

                            if (!checkPosition(index, board)) {
                                System.out.println("This spot is already taken Try another one");
                                continue;
                            }

                            assignValue(index, board, player);
                            break;

                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input Enter a number");
                            input.nextLine();
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    if (checkWin(board, player)) {
                        displayBoard(board);
                        System.out.println("Congratulations You win :)");
                        gameOver = true;
                    }

                    if (boardFull(board)) {
                        displayBoard(board);
                        System.out.println("It's a draw");
                        gameOver = true;
                    }

                    // program turn
                    int programIndex;
                    do {
                        programIndex = random();
                    } while (!checkPosition(programIndex, board));

                    assignValue(programIndex, board, program);
                    System.out.println("Program chose: " + programIndex);

                    if (checkWin(board, program)) {
                        displayBoard(board);
                        System.out.println("Program wins :(");
                        gameOver = true;
                    }

                    if (boardFull(board)) {
                        displayBoard(board);
                        System.out.println("It's a draw");
                        gameOver = true;
                    }
                }
            }
            // three rounds
            if (round == 2) {
                int userCounter = 0;
                int programCounter = 0;
                for (int i = 0; i < 3; i++) {
                    board = new char[][]{
                            {'1', '2', '3'},
                            {'4', '5', '6'},
                            {'7', '8', '9'}
                    };

                    boolean gameOver = false;
                    while (!gameOver) {
                        displayBoard(board);

                        // user turn
                        int index;
                        while (true) {
                            try {
                                System.out.print("Your turn enter a number (1-9): ");
                                index = input.nextInt();

                                if (index < 1 || index > 9) {
                                    throw new IllegalArgumentException("Invalid input Enter a number from 1 to 9");
                                }

                                if (!checkPosition(index, board)) {
                                    System.out.println("This spot is already taken Try another one");
                                    continue;
                                }

                                assignValue(index, board, player);
                                break;

                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input Enter a number");
                                input.nextLine();
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }

                        if (checkWin(board, player)) {
                            displayBoard(board);
                            System.out.println("You win this round:)");
                            userCounter++;
                            gameOver = true;
                        }

                        if (boardFull(board)) {
                            displayBoard(board);
                            System.out.println("It's a draw!");
                            break;
                        }

                        // program turn
                        int programIndex;
                        do {
                            programIndex = random();
                        } while (!checkPosition(programIndex, board));

                        assignValue(programIndex, board, program);
                        System.out.println("Program chose: " + programIndex);

                        if (checkWin(board, program)) {
                            displayBoard(board);
                            System.out.println("Program wins this round:(");
                            programCounter++;
                            gameOver = true;
                        }

                        if (boardFull(board)) {
                            displayBoard(board);
                            System.out.println("It's a draw!");
                            break;
                        }
                    }

                    System.out.println("\nAfter round " + (i + 1) + ":");
                    System.out.println("You points: " + userCounter + "\nProgram points: " + programCounter);
                    System.out.println("----------------------------------");
                }

                if (userCounter > programCounter) {
                    System.out.println("\nCongratulations You are the overall winner:)");
                } else if (programCounter > userCounter) {
                    System.out.println("\nProgram wins overall Better luck next time:(");
                } else {
                    System.out.println("\nIt's an overall draw!");
                }

            }
        } catch (InputMismatchException e) {
            System.out.println("Input must be a number");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }// main


    public static int[] translateIndex(int index) {
        int[] colRow = new int[2];
        int row = (index - 1) / 3;
        int column = (index - 1) % 3;
        colRow[0] = row;
        colRow[1] = column;
        return colRow;
    }

    public static void displayBoard(char[][] board) {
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

    public static int random() {
        Random random = new Random();
        return random.nextInt(9) + 1;
    }

    public static boolean checkPosition(int index, char[][] board) {
        boolean isEmpty = false;
        int[] position = translateIndex(index);
        if (board[position[0]][position[1]] != 'x' && board[position[0]][position[1]] != 'o') {
            isEmpty = true;
        }
        return isEmpty;
    }

    public static void assignValue(int index, char[][] board, char player) {
        int[] position = translateIndex(index);
        if (checkPosition(index, board)) {
            board[position[0]][position[1]] = player;
        }
    }

    public static boolean checkWin(char[][] board, char player) {
        boolean win = false;
        for (int i = 1; i <= 8; i++) {
            switch (i) {
                case (1):
                    if (board[0][0] == player && board[0][1] == player && board[0][2] == player) {
                        win = true;
                    }
                    break;
                case (2):
                    if (board[1][0] == player && board[1][1] == player && board[1][2] == player) {
                        win = true;
                    }
                    break;
                case (3):
                    if (board[2][0] == player && board[2][1] == player && board[2][2] == player) {
                        win = true;
                    }
                    break;
                case (4):
                    if (board[0][0] == player && board[1][0] == player && board[2][0] == player) {
                        win = true;
                    }
                    break;
                case (5):
                    if (board[0][1] == player && board[1][1] == player && board[2][1] == player) {
                        win = true;
                    }
                    break;
                case (6):
                    if (board[0][2] == player && board[1][2] == player && board[2][2] == player) {
                        win = true;
                    }
                    break;
                case (7):
                    if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
                        win = true;
                    }
                    break;
                case (8):
                    if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
                        win = true;
                    }
                    break;

            }
        }
        return win;
    }

    public static boolean boardFull(char[][] board) {
        boolean boardIsFull = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'x' && board[i][j] != 'o') {
                    boardIsFull = false;
                }
            }
        }
        return boardIsFull;
    }
}