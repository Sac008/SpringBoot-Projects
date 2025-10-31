package Easy_Problems.TicTacToe;

import Easy_Problems.TicTacToe.gamestate.GameState;
import Easy_Problems.TicTacToe.gamestate.InProgressState;
import Easy_Problems.TicTacToe.scoretracking.GameSubject;
import Easy_Problems.TicTacToe.winningstrategy.ColWinningStrategy;
import Easy_Problems.TicTacToe.winningstrategy.DiagWinningStrategy;
import Easy_Problems.TicTacToe.winningstrategy.RowWinningStrategy;
import Easy_Problems.TicTacToe.winningstrategy.WinningStrategy;

import java.util.List;

public class Game extends GameSubject {

    private final Board board;
    private GameState state;
    private final Player player1;
    private final Player player2;
    private Player winner;
    private Player currentPlayer;
    private GameStatus status;
    private final List<WinningStrategy> winningStrategies;

    public Game(Player player1 , Player player2) {
        this.board = new Board(3);
        this.state = new InProgressState();
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.winningStrategies = List.of(
                new RowWinningStrategy(),
                new ColWinningStrategy(),
                new DiagWinningStrategy()
        );
    }

    public void makeMove(Player player , int row , int col) {
        state.handleMove(this , player , row , col);
    }

    public boolean checkWinner(Player player) {
        for(WinningStrategy st : winningStrategies) {
            if(st.checkWinner(this.board , player)) {
                return true;
            }
        }
        return false;
    }

    public void switchPlayer() {
        this.currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Player getWinner() {
        return this.winner;
    }

    public void setWinner(Player player) {
        this.winner = player;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setState(GameState state) {
        this.state = state;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
        if(this.status != GameStatus.IN_PROGRESS)
            this.notifyObservers(this);
    }


}
