package Easy_Problems.TicTacToe.winningstrategy;

import Easy_Problems.TicTacToe.Board;
import Easy_Problems.TicTacToe.Player;

public interface WinningStrategy {
    public boolean checkWinner(Board board , Player player);
}
