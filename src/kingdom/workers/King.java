package kingdom.workers;

import kingdom.catalogue.Catalogue;
import kingdom.gem.Gem;
import kingdom.treasure.TreasureRoomDoor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class King implements Runnable {

    private final TreasureRoomDoor door;
    private final List<Gem> temporaryBasket;
    private final Random random = new Random();

    public King(TreasureRoomDoor door) {
        this.door = door;
        this.temporaryBasket = new ArrayList<>();
    }

    @Override
    public void run() {
        Catalogue.getInstance().log("His Majesty the King has ascended the throne, planning festivities.");

        while (!Thread.currentThread().isInterrupted()) {

            int partyCost = 50 + random.nextInt(101);
            int currentBasketValue = 0;
            temporaryBasket.clear();

            Catalogue.getInstance().log("King wants to host a party. Budget required: " + partyCost + " coins. Requesting WRITE access...");

            try {

                door.acquireWriteAccess();
                try {

                    while (currentBasketValue < partyCost) {
                        Gem gem = door.removeGem();
                        if (gem == null) {

                            Catalogue.getInstance().log("King's Audit: Vault is empty! Festivities are underfunded.");
                            break;
                        }
                        temporaryBasket.add(gem);
                        currentBasketValue += gem.getValue();
                        Catalogue.getInstance().log("King withdrew " + gem.getName()
                                + " (value: " + gem.getValue() + "). Basket total: "
                                + currentBasketValue + "/" + partyCost);
                    }

                    if (currentBasketValue >= partyCost) {

                        Catalogue.getInstance().log("SUCCESS: King hosts a lavish party costing "
                                + currentBasketValue + " coins! The court rejoices.");
                        temporaryBasket.clear();
                    } else {

                        Catalogue.getInstance().log("FAILURE: Underfunded by " + (partyCost - currentBasketValue)
                                + " coins. King cancels the party and returns all basket gems to the vault.");
                        for (Gem gem : temporaryBasket) {
                            door.addGem(gem);
                            Thread.sleep(50);
                        }
                    }
                } finally {

                    door.releaseWriteAccess();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            try {

                Thread.sleep(4000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}