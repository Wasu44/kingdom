package kingdom.treasure;

import kingdom.catalogue.Catalogue;
import kingdom.gem.Gem;

import java.util.ArrayList;
import java.util.List;

public class TreasureRoom implements TreasureRoomDoor {

    private final List<Gem> gems;

    public TreasureRoom() {
        this.gems = new ArrayList<>();
    }

    @Override
    public void acquireReadAccess() throws InterruptedException {

    }

    @Override
    public void releaseReadAccess() {

    }

    @Override
    public void acquireWriteAccess() throws InterruptedException {

    }

    @Override
    public void releaseWriteAccess() {

    }

    @Override
    public void addGem(Gem gem) {
        gems.add(gem);
        Catalogue.getInstance().log("[TreasureRoom] Deposited " + gem.getName() + " into vault. Vault size: " + gems.size());
    }

    @Override
    public synchronized Gem removeGem() {
        if (gems.isEmpty()) {
            return null;
        }
        Gem removed = gems.remove(gems.size() - 1);
        Catalogue.getInstance().log("[TreasureRoom] Withdrew " + removed.getName() + " from vault. Vault size: " + gems.size());
        return removed;
    }

    @Override
    public List<Gem> getAllGems() {
        return new ArrayList<>(gems);
    }
}