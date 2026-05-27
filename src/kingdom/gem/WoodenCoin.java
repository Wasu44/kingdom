package kingdom.gem;

public class WoodenCoin implements Gem {

    @Override
    public String getName() {
        return "WoodenCoin";
    }

    @Override
    public int getValue() {
        return 1;
    }

    @Override
    public String toString() {
        return getName() + " (Value: " + getValue() + ")";
    }
}