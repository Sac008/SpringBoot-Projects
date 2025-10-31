package Easy_Problems.SnakeLadder.Entities;

public class Dice {

    private static Dice dice = null;
    private final int min_value;
    private final int max_value;
    private Dice(int min_value , int max_value) {
        this.min_value = min_value;
        this.max_value = max_value;
    }

    public int rollDice() {
        return (int) (Math.random() * (max_value - min_value + 1) + min_value);
    }

    public static Dice getDiceInstance(int min , int max) {
        if(dice == null) {
            dice = new Dice(min , max);
        }
        return dice;
    }
}
