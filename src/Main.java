import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            char playerA = getMove(scanner, "Player A");
            char playerB = getMove(scanner, "Player B");

            String result = getResult(playerA, playerB);
            System.out.println(result);

            System.out.print("Play again? [Y/N]: ");
            String again = scanner.nextLine().trim();
            playAgain = again.equalsIgnoreCase("Y");
        }
        scanner.close();
    }

    private static char getMove(Scanner scanner, String player) {
        while (true) {
            System.out.print(player + " - Enter move (R/P/S): ");
            String input = scanner.nextLine().trim();
            if (input.length() == 1) {
                char move = Character.toUpperCase(input.charAt(0));
                if (move == 'R' || move == 'P' || move == 'S') {
                    return move;
                }
            }
            System.out.println("Invalid move. Please enter R, P, or S.");
        }
    }

    private static String getResult(char a, char b) {
        if (a == b) {
            return moveName(a) + " vs " + moveName(b) + " - It's a Tie!";
        }
        if ((a == 'R' && b == 'S') || (a == 'S' && b == 'R')) {
            String phrase = "Rock breaks Scissors";
            String winner = (a == 'R') ? "Player A wins!" : "Player B wins!";
            return phrase + " - " + winner;
        }
        if ((a == 'P' && b == 'R') || (a == 'R' && b == 'P')) {
            String phrase = "Paper covers Rock";
            String winner = (a == 'P') ? "Player A wins!" : "Player B wins!";
            return phrase + " - " + winner;
        }
        if ((a == 'S' && b == 'P') || (a == 'P' && b == 'S')) {
            String phrase = "Scissors cuts Paper";
            String winner = (a == 'S') ? "Player A wins!" : "Player B wins!";
            return phrase + " - " + winner;
        }
        return "Unexpected error.";
    }

    private static String moveName(char move) {
        switch (move) {
            case 'R': return "Rock";
            case 'P': return "Paper";
            case 'S': return "Scissors";
            default: return "";
        }
    }
}