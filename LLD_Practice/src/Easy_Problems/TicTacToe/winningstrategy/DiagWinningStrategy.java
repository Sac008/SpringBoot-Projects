package Easy_Problems.TicTacToe.winningstrategy;

import Easy_Problems.TicTacToe.Board;
import Easy_Problems.TicTacToe.Player;

public class DiagWinningStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(Board board, Player player) {
        boolean mainDiagWon = true;
        for(int i = 0; i < board.getSize(); i++) {
            if(board.getCell(i , i).getSymbol() != player.getSymbol()){
                mainDiagWon = false;
                break;
            }
         }

        if(mainDiagWon) return true;

        boolean antiDiagWin = true;
        for(int i = 0; i < board.getSize(); i++) {
            if(board.getCell(i , board.getSize() - 1 - i).getSymbol() != player.getSymbol()) {
                antiDiagWin = false;
                break;
            }
        }
        return antiDiagWin;
    }
}
