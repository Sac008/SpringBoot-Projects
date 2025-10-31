package Easy_Problems.TicTacToe;

public class Cell {

    private PlayerSymbol symbol;

    public Cell() {
        this.symbol = PlayerSymbol.EMPTY;
    }

    public PlayerSymbol getSymbol() {
        return symbol;
    }

    public void setSymbol(PlayerSymbol symbol) {
        this.symbol = symbol;
    }
}
