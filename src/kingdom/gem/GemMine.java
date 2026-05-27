package kingdom.gem;

import java.util.HashMap;
import java.util.Map;

public class GemMine {

    private static final Map<String, Gem> gemRegistry = new HashMap<>();

    static {
        gemRegistry.put("Diamond", new Diamond());
        gemRegistry.put("Ruby", new Ruby());
        gemRegistry.put("Emerald", new Emerald());
        gemRegistry.put("WoodenCoin", new WoodenCoin());
    }

    public Gem getGem(String type) {
        Gem gem = gemRegistry.get(type);
        if (gem == null) {

            return gemRegistry.get("WoodenCoin");
        }
        return gem;
    }
}