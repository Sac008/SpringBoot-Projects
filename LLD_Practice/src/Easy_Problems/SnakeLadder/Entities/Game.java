package Easy_Problems.SnakeLadder.Entities;



import Easy_Problems.SnakeLadder.GameStatus;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Game {

    private Board board;
    private Queue<Player> players;
    private Dice dice;
    private GameStatus status;
    private Player winner;

    public void setBoard(Board board) {
        this.board = board;
    }

    public void setPlayers(Queue<Player> players) {
        this.players = players;
    }

    public void setDice(Dice dice) {
        this.dice = dice;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public static GameBuilder getBuilder() {
        return new GameBuilder();
    }

    public void play() {
        this.status = GameStatus.RUNNING;
        System.out.println("Game Started!");

        while(this.status == GameStatus.RUNNING) {
            Player currentPlayer = this.players.poll();
            takeTurn(currentPlayer);

            if(this.status == GameStatus.RUNNING) {
                this.players.add(currentPlayer);
            }
        }

        System.out.println("Game Finished!");
        if(this.winner != null) {
            System.out.printf("The winner is %s!\n", winner.getName());
        }
    }

    public void takeTurn(Player player) {
        int diceValue = this.dice.rollDice();
        System.out.printf("\n%s's turn. Rolled a %d.\n", player.getName(), diceValue);
        int playerCurrentPosition = player.getPosition();
        int nextPosition = playerCurrentPosition + diceValue;

        if(nextPosition > board.getSize()) {
            System.out.println("OOPS went beyond 100! Your turn skipped");
            return;
        }

        if(nextPosition == board.getSize()) {
            player.setPosition(nextPosition);
            this.status = GameStatus.ENDED;
            this.winner = player;
            System.out.printf("Hooray! %s reached the final square %d and won!\n", player.getName(), board.getSize());
            return;
        }

        int finalPosition = board.getFinalPosition(nextPosition);
        if(finalPosition > nextPosition) {
            System.out.printf("Wow! %s found a ladder 🪜 at %d and climbed to %d.\n", player.getName(), nextPosition, finalPosition);
        }
        else if(finalPosition < nextPosition) {
            System.out.printf("Oh no! %s was bitten by a snake 🐍 at %d and slid down to %d.\n", player.getName(), nextPosition, finalPosition);
        }
        else {
            System.out.printf("%s moved from %d to %d.\n", player.getName(), playerCurrentPosition, finalPosition);
        }
        player.setPosition(nextPosition);
        if(diceValue == 6) {
            System.out.printf("%s rolled a 6 and gets another turn!\n", player.getName());
            takeTurn(player);
        }
    }

    public static class GameBuilder {
        private Board board;
        private Queue<Player> players;
        private Dice dice;
        private GameStatus status;

        public GameBuilder setBoard(int boardSize , List<BoardEntity> boardEntities) {
            this.board = new Board(boardSize , boardEntities);
            return this;
        }

        public GameBuilder setPlayers(List<String> playerNames) {
            if(playerNames.size() < 2) {
                throw new IllegalArgumentException("Players must be 2 or greater to play this game");
            }
            this.players = new LinkedList<>();
            for(String name: playerNames) {
                this.players.add(new Player(name));
            }
            return this;
        }

        public GameBuilder setDice(int min_value , int max_value) {
            this.dice = Dice.getDiceInstance(min_value , max_value);
            return this;
        }

        public GameBuilder setStatus() {
            this.status = GameStatus.NOT_STARTED;
            return this;
        }

        public Game Build() {
            if(players == null || dice == null || board == null) {
                throw new IllegalArgumentException("Board , Players and Dice must be set before: starting the game");
            }
            Game newGame = new Game();
            newGame.setBoard(this.board);
            newGame.setPlayers(this.players);
            newGame.setDice(this.dice);
            newGame.setStatus(this.status);
            return newGame;
        }
    }


}
