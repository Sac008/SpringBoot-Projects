package Easy_Problems.SnakeLadder.Entities;

import Easy_Problems.TicTacToe.Board;

public abstract class BoardEntity {
    private final int start;
    private final int end;

    public BoardEntity(int start , int end) {
        this.start = start;
        this.end = end;
    }

    public int getStartPosition() {
        return this.start;
    }

    public int getEndPosition() {
        return this.end;
    }
}
