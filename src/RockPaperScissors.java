import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Let´s play Rock Paper Scissors!");
        System.out.println("How many rounds of Rock-Paper-Scissors would you like to play?");
        int rounds = Integer.parseInt(scanner.nextLine());

        int playerScore = 0;
        int computerScore = 0;

        for (int i = 0; i < rounds; i++) {
            int result = playRockPaperScissors(scanner);

            if (result == 1) {
                playerScore++;
            } else if (result == -1) {
                computerScore++;
            }

            System.out.printf("Score after round %d: Player %d - %d Computer%n%n",
                i + 1, playerScore, computerScore);
        }
    }

    static int playRockPaperScissors(Scanner scanner) {
        // Getting input from the user
        System.out.println("Make a move! Type - rock, paper or scissors");
        String playerMove = scanner.nextLine();

        // Getting input from the computer
        Random random = new Random();
        int randomNumber = random.nextInt(3);

        String computerMove;
        if (randomNumber == 0) {
            computerMove = "rock";
        } else if (randomNumber == 1) {
            computerMove = "paper";
        } else {
            computerMove = "scissors";
        }
        System.out.println("Computer chose " + computerMove + "!");

        // Print results
        if (playerMove.equals(computerMove)) {
            System.out.println("It's a draw!");
            return 0;
        } else if (playerWins(playerMove, computerMove)) {
            System.out.println("Player wins!");
            return 1;
        } else {
            System.out.println("Computer wins!");
            return -1;
        }
    }

    static boolean playerWins(String playerMove, String computerMove) {
        if (playerMove.equals("rock")) {
            return computerMove.equals("scissors");
        } else if (playerMove.equals("paper")) {
            return computerMove.equals("rock");
        } else {
            return computerMove.equals("paper");
        }
    }
}
