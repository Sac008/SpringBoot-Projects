package Easy_Problems.TicTacToe;

public enum PlayerSymbol {
    X('X'),
    O('O'),
    EMPTY('-');

    private final char symbol;

    PlayerSymbol(char symbol) {
        this.symbol = symbol;
    }

    public char getChar() {
        return symbol;
    }
}
