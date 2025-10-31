package Easy_Problems.TicTacToe.scoretracking;

import Easy_Problems.TicTacToe.Game;
import Easy_Problems.TicTacToe.gamestate.GameState;

import java.util.ArrayList;
import java.util.List;

public abstract class GameSubject {

    List<GameObserver> observers;

    public GameSubject() {
        this.observers = new ArrayList<>();
    }

    public void registerObserver(GameObserver observer) {
        this.observers.add(observer);
    }

    public void removeObserver(GameObserver gameObserver) {
        this.observers.add(gameObserver);
    }

    public void notifyObservers(Game game) {
        for(GameObserver observer: observers) {
            observer.update(game.getWinner());
        }
    }
}
