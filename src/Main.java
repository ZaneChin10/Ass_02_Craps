import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        boolean gameOver = false;
        boolean done = false;
        String playAgainYN = "";
        String trash = "";

        do
        {
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int crapsRoll1 = die1 + die2;
            gameOver = false;

            if(crapsRoll1 == 7 || crapsRoll1 == 11)
            {
                System.out.println("Die 1: " + die1 + ", Die 2: " + die2 + ", Total: " + crapsRoll1 + "\nYou scored a natural, you win!");
                gameOver = true;
            }
            else if(crapsRoll1 == 2 || crapsRoll1 == 3 || crapsRoll1 == 12)
            {
                System.out.println("Die 1: " + die1 + ", Die 2: " + die2 + ", Total: " + crapsRoll1 + "\nYou crapped out, you lose!");
                gameOver = true;
            }
            else {
                System.out.println("Die 1: " + die1 + ", Die 2: " + die2 + ", Total: " + crapsRoll1 + "\nRoll this sum to win, roll a 7 to lose.");
                System.out.println("The point is now " + crapsRoll1 + ". Good luck!");
                do {
                    int die3 = rnd.nextInt(6) + 1;
                    int die4 = rnd.nextInt(6) + 1;
                    int crapsRoll2 = die3 + die4;

                    System.out.println("Die 1: " + die3 + ", Die 2: " + die4 + ", Total: " + crapsRoll2 + ".");
                    if (crapsRoll2 == 7) {
                        System.out.println("You lose!");
                        gameOver = true;
                    } else if (crapsRoll2 == crapsRoll1) {
                        System.out.println("You got your original sum, you win!");
                        gameOver = true;
                    } else {
                        System.out.println("Try again.");
                    }
                } while (!gameOver);
            }
            System.out.println(); // blank line to separate games
            do {
                System.out.print("Would you like to play again? [Y/N]: ");
                playAgainYN = in.nextLine();

                if (playAgainYN.equalsIgnoreCase("Y")) {
                    done = false;
                    break;
                } else if (playAgainYN.equalsIgnoreCase("N")) {
                    done = true;
                    break;
                } else {
                    trash = playAgainYN;
                    System.out.println("Invalid input, please enter [Y/N]. Not: " + trash);
                }
            }while (true);
            System.out.println(); // another blank line
        }while(!done);
        System.out.println("Thanks for playing!");

    }
}
