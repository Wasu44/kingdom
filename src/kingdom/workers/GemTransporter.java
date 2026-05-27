package kingdom.workers;

import kingdom.catalogue.Catalogue;
import kingdom.deposit.GemDeposit;
import kingdom.gem.Gem;
import kingdom.treasure.TreasureRoomDoor;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GemTransporter implements Runnable {

    private final GemDeposit deposit;
    private final TreasureRoomDoor door;
    private final List<Gem> carriage;
    private final Random random = new Random();

    public GemTransporter(GemDeposit deposit) {
        this.deposit = deposit;
        this.door = null;
        this.carriage = new ArrayList<>();
    }

    public GemTransporter(GemDeposit deposit, TreasureRoomDoor door) {
        this.deposit = deposit;
        this.door = door;
        this.carriage = new ArrayList<>();
    }

    @Override
    public void run() {
        Catalogue.getInstance().log("Transporter started operation. Mode: " + (door == null ? "Part 2 (Raw)" : "Part 3 (Proxy-Vault)"));

        while (!Thread.currentThread().isInterrupted()) {

            int targetValue = 50 + random.nextInt(151);
            int currentAccumulatedValue = 0;
            carriage.clear();

            Catalogue.getInstance().log("Carriage target value set to: " + targetValue + " coins.");

            while (currentAccumulatedValue < targetValue) {
                Gem gem = deposit.take();
                if (gem != null) {
                    carriage.add(gem);
                    currentAccumulatedValue += gem.getValue();
                    Catalogue.getInstance().log("Carriage acquired " + gem.getName()
                            + " (value: " + gem.getValue() + "). Carriage total: "
                            + currentAccumulatedValue + "/" + targetValue);
                }
            }

            Catalogue.getInstance().log("TARGET MET! Carriage achieved value "
                    + currentAccumulatedValue + " >= target " + targetValue
                    + ". Transporting gems to the castle...");

            try {

                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            if (door != null) {
                Catalogue.getInstance().log("Arrived at castle. Requesting WRITE access to the vault...");
                try {

                    door.acquireWriteAccess();
                    try {

                        for (Gem gem : carriage) {
                            door.addGem(gem);

                            Thread.sleep(50);
                        }
                    } finally {

                        door.releaseWriteAccess();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                Catalogue.getInstance().log("DELIVERED: Transporter unloaded " + carriage.size()
                        + " gems and released WRITE access. Heading back to the deposit.");
            } else {

                Catalogue.getInstance().log("DELIVERED: Carriage of " + carriage.size()
                        + " gems has arrived and unloaded safely (Part 2 mode). Heading back to the deposit.");
            }
        }
    }
}