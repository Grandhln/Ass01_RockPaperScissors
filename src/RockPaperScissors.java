import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playAgain;

        do {
            String playerA = "";
            String playerB = "";
            boolean validMove;

            do {
                System.out.print("Player A, enter your move (R, P, S): ");
                playerA = in.nextLine();

                if (playerA.equalsIgnoreCase("R") || playerA.equalsIgnoreCase("P") || playerA.equalsIgnoreCase("S")) {
                    validMove = true;
                } else {
                    validMove = false;
                    System.out.println("Invalid move. Please enter R, P, or S.");
                }
            } while (!validMove);

            do {
                System.out.print("Player B, enter your move (R, P, S): ");
                playerB = in.nextLine();

                if (playerB.equalsIgnoreCase("R") || playerB.equalsIgnoreCase("P") || playerB.equalsIgnoreCase("S")) {
                    validMove = true;
                } else {
                    validMove = false;
                    System.out.println("Invalid move. Please enter R, P, or S.");
                }
            } while (!validMove);

            System.out.println();

            if (playerA.equalsIgnoreCase(playerB)) {
                if (playerA.equalsIgnoreCase("R")) {
                    System.out.println("Rock vs Rock it's a Tie!");
                } else if (playerA.equalsIgnoreCase("P")) {
                    System.out.println("Paper vs Paper it's a Tie!");
                } else {
                    System.out.println("Scissors vs Scissors it's a Tie!");
                }
            }
            else if (playerA.equalsIgnoreCase("R")) {
                if (playerB.equalsIgnoreCase("S")) {
                    System.out.println("Rock breaks Scissors. Player A wins!");
                } else {
                    System.out.println("Paper covers Rock. Player B wins!");
                }
            }
            else if (playerA.equalsIgnoreCase("P")) {
                if (playerB.equalsIgnoreCase("R")) {
                    System.out.println("Paper covers Rock. Player A wins!");
                } else {
                    System.out.println("Scissors cuts Paper. Player B wins!");
                }
            }
            else if (playerA.equalsIgnoreCase("S")) {
                if (playerB.equalsIgnoreCase("P")) {
                    System.out.println("Scissors cuts Paper. Player A wins!");
                } else {
                    System.out.println("Rock breaks Scissors. Player B wins!");
                }
            }

            System.out.println();
            System.out.print("Do you want to play again? [Y/N]: ");
            playAgain = in.nextLine();

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("Thanks for playing!");
    }
}