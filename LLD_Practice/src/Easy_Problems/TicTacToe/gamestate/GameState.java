package Easy_Problems.TicTacToe.gamestate;

import Easy_Problems.TicTacToe.Game;
import Easy_Problems.TicTacToe.Player;

public interface GameState {
    void handleMove(Game game , Player player , int row , int col);
}
