package Easy_Problems.TicTacToe;

public class Player {

    private final String name;

    private final PlayerSymbol symbol;

    public Player(String name , PlayerSymbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public PlayerSymbol getSymbol() {
        return symbol;
    }
}
