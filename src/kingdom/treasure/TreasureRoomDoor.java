package kingdom.treasure;

import kingdom.gem.Gem;
import java.util.List;

public interface TreasureRoomDoor {

    void acquireReadAccess() throws InterruptedException;

    void releaseReadAccess();

    void acquireWriteAccess() throws InterruptedException;

    void releaseWriteAccess();

    void addGem(Gem gem);

    Gem removeGem();

    List<Gem> getAllGems();
}