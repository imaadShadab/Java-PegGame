package peggame;

import java.util.Scanner;

public class Project1Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x");
        System.out.print("Enter filename: ");

        String filename = scanner.nextLine();

        try {

            PegGame game = fileReader.reader(filename);
            PegGameCLI.playGame(game);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
