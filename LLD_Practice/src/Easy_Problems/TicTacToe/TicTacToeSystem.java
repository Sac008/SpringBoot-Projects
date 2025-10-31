package Easy_Problems.TicTacToe;

import Easy_Problems.TicTacToe.scoretracking.ScoreBoard;

public class TicTacToeSystem {

    private static volatile TicTacToeSystem instance;

    private Game game;

    private final ScoreBoard scoreBoard;

    private TicTacToeSystem() {
        this.scoreBoard = new ScoreBoard();
    }

    public static synchronized TicTacToeSystem getInstance() {
        if(instance == null) {
            instance = new TicTacToeSystem();
        }
        return instance;
    }

    public void createGame(Player player1 , Player player2) {
        this.game = new Game(player1 , player2);
        this.game.registerObserver(this.scoreBoard);
        System.out.println("Game between " + player1.getName() + " and " + player2.getName() + " has started");
    }

    public void makeMove(Player player , int row , int col) {
        if(game == null) {
            System.out.println("No game in progress: First start a new game");
            return;
        }

        try {
            System.out.printf("%s plays at (%d, %d)%n", player.getName(), row, col);
            game.makeMove(player , row  , col);
            System.out.println("Game status: " + game.getStatus());
            if(game.getWinner() != null) {
                System.out.println("Winner: " + game.getWinner().getName());
            }
        } catch(InvalidMoveException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void printBoard() {
        this.game.getBoard().printBoard();
    }

    public void printScoreBoard() {
        scoreBoard.printScoreBoard();
    }


}
