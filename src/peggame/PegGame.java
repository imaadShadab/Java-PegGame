package peggame;

import java.util.Collection;

public interface PegGame {

    Collection<Move> getPossibleMoves();

    GameState getgGamestate();

    void makeMove(Move move) throws PegGameException;

}