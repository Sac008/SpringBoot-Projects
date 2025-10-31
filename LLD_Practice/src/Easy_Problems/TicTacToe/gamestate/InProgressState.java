package Easy_Problems.TicTacToe.gamestate;

import Easy_Problems.TicTacToe.*;

public class InProgressState implements GameState{
    @Override
    public void handleMove(Game game, Player player, int row, int col) {
        if(game.getCurrentPlayer() != player) {
            throw new InvalidMoveException("Not your turn!");
        }

        game.getBoard().placeSymbol(row , col , player.getSymbol());

        if(game.checkWinner(player)) {
            game.setWinner(player);
            game.setState(new WinnerState());
            game.setStatus(player.getSymbol() == PlayerSymbol.X ? GameStatus.WINNER_X : GameStatus.WINNER_O);
        }
        else if(game.getBoard().isFull()) {
            game.setStatus(GameStatus.DRAW);
            game.setState(new DrawState());
        }
        else {
            game.switchPlayer();
        }
    }
}
