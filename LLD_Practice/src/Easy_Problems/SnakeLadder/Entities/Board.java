package Easy_Problems.SnakeLadder.Entities;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {

    private final int size;
    private final Map<Integer ,Integer> snakesAndLadders;

    public Board(int size , List<BoardEntity> boardEntities) {
        this.size = size;
        this.snakesAndLadders = new HashMap<>();
        for(BoardEntity be : boardEntities) {
            this.snakesAndLadders.put(be.getStartPosition() , be.getEndPosition());
        }
    }

    public int getSize() {
        return size;
    }

    public int getFinalPosition(int start) {
        return this.snakesAndLadders.getOrDefault(start , start);
    }
}
