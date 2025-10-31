package Easy_Problems.TicTacToe;

public class Board {

    private int size;

    private Cell[][] grid;

    private int movesCount;

    public Board(int size) {
        this.size = size;
        grid = new Cell[size][size];
        this.movesCount = 0;
        initializeGrid();
    }

    private void initializeGrid() {
        for(int i = 0; i < this.size; i++) {
            for(int j = 0; j < this.size; j++) {
                grid[i][j] = new Cell();
            }
        }
    }

    public boolean placeSymbol(int row , int col , PlayerSymbol symbol) {
        checkValidity(row , col);
        if(grid[row][col].getSymbol() != symbol.EMPTY) {
            throw new InvalidMoveException("Invalid move: already filled position");
        }

        grid[row][col].setSymbol(symbol);
        movesCount++;
        return true;
    }

    public Cell getCell(int row , int col) {
        checkValidity(row , col);
        return grid[row][col];
    }

    private void checkValidity(int row , int col) {
        if((row < 0 || row >= size) || (col < 0 || col >= size)) {
            throw new InvalidMoveException("Invalid Position: out of bounds");
        }
    }

    public boolean isFull() {
        return movesCount == size * size;
    }

    public void printBoard() {
        System.out.println("------------------------");
        for(int i = 0; i < size; i++) {
            System.out.println("|");
            for(int j = 0; j < size; j++) {
                System.out.println(grid[i][j].getSymbol());
                System.out.println("|");
            }
        }
    }

    public int getSize() {
        return size;
    }
}
