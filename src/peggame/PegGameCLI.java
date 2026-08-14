package peggame;

import java.util.Scanner;

public class PegGameCLI {

    public static void playGame(PegGame game) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("");
            System.out.println(game.toString());

            System.out.println("Possible Moves:");
            for (Move possibleMove : game.getPossibleMoves()) {
                System.out.println("{" + possibleMove + "}");
            }
            System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("Enter 'move r1 c1 r2 c2' to make a move or 'quit' to exit: ");
            System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
            System.out.println("ONLY ENTER THE COORDINATES EX: 0 0 1 1 AND NOT r0 c0 r1 c1");
            System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");

            System.out.print(">>>");

            String input = scanner.nextLine();
            String[] tokens = input.split("\\s+");

            if (tokens[0].compareTo("quit") == 0) {
                System.out.println("Thank you for playing!");
                break;
            } else if (tokens[0].compareTo("move") == 0) {

                try {
                    int r1 = Integer.parseInt(tokens[1]);
                    int c1 = Integer.parseInt(tokens[2]);
                    int r2 = Integer.parseInt(tokens[3]);
                    int c2 = Integer.parseInt(tokens[4]);

                    Move move = new Move(new Location(r1, c1), new Location(r2, c2));

                    game.makeMove(move);

                    if (game.getgGamestate() == GameState.STALEMATE) {
                        System.out.println(
                                "No more possible moves, The game has ended in a Stalemate. Better luck next time.");
                        break;
                    } else if (game.getgGamestate() == GameState.WON) {
                        System.out.println("Congratulations!!! You have won the game.");
                        break;
                    }

                } catch (Exception e) {
                    System.out.println("Invalid move: " + e.getMessage());
                }
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        PegGame game = new squareGame(5);
        playGame(game);
    }
}
