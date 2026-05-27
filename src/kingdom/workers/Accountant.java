package kingdom.workers;

import kingdom.catalogue.Catalogue;
import kingdom.gem.Gem;
import kingdom.treasure.TreasureRoomDoor;

import java.util.List;

public class Accountant implements Runnable {

    private final TreasureRoomDoor door;

    public Accountant(TreasureRoomDoor door) {
        this.door = door;
    }

    @Override
    public void run() {
        Catalogue.getInstance().log("Accountant started auditing service.");

        while (!Thread.currentThread().isInterrupted()) {
            Catalogue.getInstance().log("Accountant initiating new audit cycle. Requesting READ access...");

            try {

                door.acquireReadAccess();
                try {

                    List<Gem> gems = door.getAllGems();
                    int totalValue = 0;

                    for (Gem gem : gems) {
                        totalValue += gem.getValue();
                        Thread.sleep(50);
                    }
                    Catalogue.getInstance().log("AUDIT COMPLETE: Vault contains " + gems.size()
                            + " gems valued at " + totalValue + " coins.");
                } finally {

                    door.releaseReadAccess();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            try {

                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}