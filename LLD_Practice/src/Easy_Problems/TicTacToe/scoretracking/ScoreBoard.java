package Easy_Problems.TicTacToe.scoretracking;

import Easy_Problems.TicTacToe.Player;
import Easy_Problems.TicTacToe.PlayerSymbol;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ScoreBoard implements GameObserver{

    private Map<String , Integer> scores;

    public ScoreBoard() {
        scores = new ConcurrentHashMap<>();
    }
    @Override
    public void update(Player player) {
       if(player != null) {
           scores.put(player.getName() , scores.getOrDefault(player.getName(), 0)+1);
           System.out.printf("[Scoreboard] %s wins! Their new score is %d.%n", player.getName(), scores.get(player.getName()));
       }
    }

    public void printScoreBoard() {
        System.out.println("\n--- overall scoreboard ----");
        if(scores.size() == 0) {
            System.out.println("No one has won till now");
        }

        this.scores.forEach((playerName , score) -> {
            System.out.printf("Player: %-10s | Wins: %d%n", playerName, score);
        });
        System.out.println("-------------------------------\n");
    }
}
