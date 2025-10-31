package Easy_Problems.SnakeLadder.Entities;

import java.util.Arrays;
import java.util.List;

public class GameDemo {

    public static void main(String[] args) {
        List<BoardEntity> entities = List.of(
                new Snake(17, 7), new Snake(54, 34),
                new Snake(62, 19), new Snake(98, 79),
                new Ladder(3, 38), new Ladder(24, 33),
                new Ladder(42, 93), new Ladder(72, 84)
        );

        List<String> players = Arrays.asList("Alice", "Bob", "Charlie");

        Game game = Game.getBuilder()
                        .setBoard(100 , entities)
                        .setDice(1 , 6)
                        .setPlayers(players)
                        .setStatus().Build();

        game.play();
    }
}
