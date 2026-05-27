package kingdom.workers;

import kingdom.gem.Gem;
import kingdom.gem.GemMine;
import java.util.Random;

public class FastMinerStrategy implements MiningStrategy {

    private final Random random = new Random();

    @Override
    public Gem mine(GemMine mine) {
        try {

            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return random.nextBoolean() ? mine.getGem("WoodenCoin") : mine.getGem("Emerald");
    }
}