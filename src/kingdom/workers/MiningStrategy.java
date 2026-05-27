package kingdom.workers;

import kingdom.gem.Gem;
import kingdom.gem.GemMine;

public interface MiningStrategy {

    Gem mine(GemMine mine);
}