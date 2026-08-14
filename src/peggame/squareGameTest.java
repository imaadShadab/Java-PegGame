package peggame;

import java.util.Collection;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class squareGameTest {
    private squareGame squareBoard;

    @Before
    public void setup() {
        squareBoard = new squareGame(5);
    }

    @Test
    public void testGetPossibleMoves() {
        @SuppressWarnings("unused")
        Collection<Move> moves = squareBoard.getPossibleMoves();

    }

    @Test
    public void testGetgGamestate() {
        @SuppressWarnings("unused")
        GameState state = squareBoard.getgGamestate();

    }

    @Test
    public void testMakeMove() {
        squareBoard.board[0][0] = 1;
        squareBoard.board[0][1] = 1;
        Move move = new Move(new Location(0, 0), new Location(0, 2));
        try {
            squareBoard.makeMove(move);
        } catch (PegGameException e) {
            Assert.fail("Provide a valid move");
        }
        Assert.assertEquals(1, squareBoard.board[0][2]);
        Assert.assertEquals(0, squareBoard.board[0][0]);
        Assert.assertEquals(0, squareBoard.board[0][1]);
    }

    @Test
    public void testToString() {
        @SuppressWarnings("unused")
        String boardString = squareBoard.toString();
    }
}
