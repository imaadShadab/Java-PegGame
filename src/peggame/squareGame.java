package peggame;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class squareGame implements PegGame {
    int[][] board;
    @SuppressWarnings("unused")
    private GameState currentstate;

    public squareGame(int size) {
        this.board = new int[size][size];
        this.currentstate = GameState.IN_PROGRESS;
    }

    @Override
    public String toString() {
        StringBuilder gameboard = new StringBuilder();
        for (int[] row : board) {
            for (int col : row) {
                gameboard.append(col == 1 ? " o " : (col == 0 ? " x " : " - "));
            }
            gameboard.append("\n");
        }
        return gameboard.toString();
    }

    @Override
    public Collection<Move> getPossibleMoves() {
        List<Move> legalMoves = new ArrayList<>();

        int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == 1) {
                    for (int[] direction : directions) {
                        int newRow = row + 2 * direction[0];
                        int newCol = col + 2 * direction[1];

                        int middleRow = row + direction[0];
                        int middleCol = col + direction[1];
                        if (isValidPosition(newRow, newCol)
                                && board[middleRow][middleCol] == 1
                                && board[newRow][newCol] == 0) {
                            legalMoves.add(new Move(new Location(row, col), new Location(newRow, newCol)));
                        }
                    }
                }
            }
        }

        return legalMoves;
    }

    private boolean isValidPosition(int row, int col) {
        return row >= 0 && col >= 0 && row < board.length && col < board[row].length;
    }

    @Override
    public GameState getgGamestate() {
        int pegs = 0;
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == 1) {
                    pegs++;
                }
            }
        }

        if (pegs == 0) {
            return GameState.NOT_STARTED;
        }  else if (pegs == 1) {
            return GameState.WON;
        } else if (pegs > 1 && getPossibleMoves().isEmpty()) {
            return GameState.STALEMATE;
        }  else {
            return GameState.IN_PROGRESS;
        }
    }

    @Override
    public void makeMove(Move move) throws PegGameException {
        Location from = move.getFrom();
        Location to = move.getTo();

        if (!isValidPosition(from.getRow(), from.getColumn())
                || !isValidPosition(to.getRow(), to.getColumn())) {
            throw new PegGameException("Illegal move!");
        }

        int rowDifference = Math.abs(from.getRow() - to.getRow());
        int colDifference = Math.abs(from.getColumn() - to.getColumn());
        boolean isHorizontalMove = rowDifference == 0 && colDifference == 2;
        boolean isVerticalMove = rowDifference == 2 && colDifference == 0;
        if (!isHorizontalMove && !isVerticalMove) {
            throw new PegGameException("Illegal move!");
        }

        if (board[from.getRow()][from.getColumn()] != 1) {
            throw new PegGameException("Invalid move! The Peg must move to an empty spot.");
        }

        if (board[to.getRow()][to.getColumn()] != 0) {
            throw new PegGameException("Invalid move! The Peg must move to an empty spot.");
        }

        int middleRow = from.getRow() + (to.getRow() - from.getRow()) / 2;
        int middleCol = from.getColumn() + (to.getColumn() - from.getColumn()) / 2;
        if (board[middleRow][middleCol] != 1) {
            throw new PegGameException("Invalid move! A peg must be jumped.");
        }
        board[middleRow][middleCol] = 0;

        board[from.getRow()][from.getColumn()] = 0;
        board[to.getRow()][to.getColumn()] = 1;
    }

}
