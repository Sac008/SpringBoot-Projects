package Easy_Problems.SnakeLadder.Entities;

import Easy_Problems.TicTacToe.Board;

public class Ladder extends BoardEntity {

    public Ladder(int start , int end) {
        super(start , end);
        if(start >= end) {
            throw new IllegalArgumentException("start position should be less than end position");
        }
    }
}
