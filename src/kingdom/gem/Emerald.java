package kingdom.gem;

public class Emerald implements Gem {

    @Override
    public String getName() {
        return "Emerald";
    }

    @Override
    public int getValue() {
        return 10;
    }

    @Override
    public String toString() {
        return getName() + " (Value: " + getValue() + ")";
    }
}