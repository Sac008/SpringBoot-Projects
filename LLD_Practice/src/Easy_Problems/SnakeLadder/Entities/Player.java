package Easy_Problems.SnakeLadder.Entities;

public class Player {

    private int position;
    private final String name;

    public Player(String name) {
        this.name = name;
        this.position = 0;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getName() {
        return this.name;
    }
}
