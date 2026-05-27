package kingdom.workers;

import kingdom.gem.Gem;
import kingdom.gem.GemMine;
import java.util.Random;

public class SlowMinerStrategy implements MiningStrategy {

    private final Random random = new Random();

    @Override
    public Gem mine(GemMine mine) {
        try {

            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return random.nextBoolean() ? mine.getGem("Diamond") : mine.getGem("Ruby");
    }
}