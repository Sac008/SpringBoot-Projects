package Easy_Problems.TicTacToe.winningstrategy;

import Easy_Problems.TicTacToe.Board;
import Easy_Problems.TicTacToe.Player;

public class RowWinningStrategy implements WinningStrategy{

    public boolean checkWinner(Board board , Player player) {
        boolean won = true;
        for(int row = 0; row < board.getSize(); row++) {
            for(int col = 0; col < board.getSize(); col++) {
                if(board.getCell(row , col).getSymbol() != player.getSymbol()) {
                    won = false;
                    break;
                }
            }
            if(won) break;
        }
        return won;
    }
}