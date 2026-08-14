package peggame;

import java.io.BufferedReader;
import java.io.FileReader;

public class fileReader {
    public static squareGame reader(String filename)
            throws Exception {

        FileReader fr = new FileReader(filename);
        BufferedReader reader = new BufferedReader(fr);
        int size = Integer.parseInt(reader.readLine());
        squareGame game = new squareGame(size);

        for (int row = 0; row < size; row++) {
            String line = reader.readLine();
            for (int col = 0; col < size; col++) {
                if (line.charAt(col) == 'o') {
                    game.board[row][col] = 1;
                } else {
                    game.board[row][col] = 0;
                }

            }
        }

        reader.close();
        return game;
    }

    public static void testBoard(PegGame test2) {

        throw new UnsupportedOperationException("Unimplemented method 'testBoard'");
    }
}
