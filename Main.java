package org.example;

import java.util.Scanner;
import java.util.Random;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println(" Tic Tac Toe ");
        System.out.println(" GO The Game ");
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        char[][] board = new char[3][3];
        int number = 1;
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                board[row][column] = (char) (number + '0');
                number++;
            }
        }
        displayBoard(board);
        int position;

        while (checkWinner(board) == ' ' && !isBoardFull(board)) {


            while (true) {

                System.out.print("Enter position (1-9) ");

                try {
                    position = sc.nextInt();
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input! Please enter a number.");

                    sc.next();
                    continue;
                }

                if (position < 1 || position > 9) {
                    System.out.println("Invalid position!");
                    continue;
                }

                int row = (position - 1) / 3;
                int column = (position - 1) % 3;
                System.out.println("Player position " + position);
                if (board[row][column] == 'X' ||
                        board[row][column] == 'O') {

                    System.out.println("Position not available");
                    continue;
                }

                board[row][column] = 'X';
                break;
            }

            displayBoard(board);

            if (checkWinner(board) != ' ' || isBoardFull(board)) {
                break;
            }

            computerTurn(board, random);

            displayBoard(board);
        }

        char winner = checkWinner(board);

        if (winner == 'X') {
            System.out.println("Player Wins");
        } else if (winner == 'O') {
            System.out.println("Computer Wins");
        } else {
            System.out.println(" Draw ");
        }
    }

    /* METHODS  */
    public static void displayBoard(char[][] board) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(" " + board[i][j] + " ");
                if (j < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }

    public static void computerTurn(char[][] board, Random random) {

        int row;
        int column;

        while (true) {

            row = random.nextInt(3);
            column = random.nextInt(3);


            if (board[row][column] != 'X' &&
                    board[row][column] != 'O') {

                board[row][column] = 'O';
                System.out.println("Computer position " +
                        (row * 3 + column + 1));

                System.out.println("Computer chose a position");

                break;
            }
        }

    }

    public static char checkWinner(char[][] board) {
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == board[i][1] &&
                    board[i][1] == board[i][2]) {

                if (board[i][0] == 'X' || board[i][0] == 'O') {
                    return board[i][0];
                }
            }
        }

        for (int j = 0; j < 3; j++) {

            if (board[0][j] == board[1][j] &&
                    board[1][j] == board[2][j]) {

                if (board[0][j] == 'X' || board[0][j] == 'O') {
                    return board[0][j];
                }
            }
        }

        if (board[0][0] == board[1][1] &&
                board[1][1] == board[2][2]) {

            if (board[0][0] == 'X' || board[0][0] == 'O') {
                return board[0][0];
            }
        }

        if (board[0][2] == board[1][1] &&
                board[1][1] == board[2][0]) {

            if (board[0][2] == 'X' || board[0][2] == 'O') {
                return board[0][2];
            }
        }

        return ' ';
    }

    public static boolean isBoardFull(char[][] board) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] != 'X' &&
                        board[i][j] != 'O') {

                    return false;
                }
            }
        }

        return true;
    }

}


