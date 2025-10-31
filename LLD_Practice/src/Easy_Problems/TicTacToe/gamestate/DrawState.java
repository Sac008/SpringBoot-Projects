package Easy_Problems.TicTacToe.gamestate;

import Easy_Problems.TicTacToe.Game;
import Easy_Problems.TicTacToe.InvalidMoveException;
import Easy_Problems.TicTacToe.Player;

public class DrawState implements GameState{
    @Override
    public void handleMove(Game game, Player player, int row, int col) {
        throw new InvalidMoveException("Game already over due to draw");
    }
}
