package kingdom.core;

import kingdom.catalogue.Catalogue;
import kingdom.deposit.GemDeposit;
import kingdom.gem.GemMine;
import kingdom.treasure.TreasureRoom;
import kingdom.treasure.TreasureRoomDoor;
import kingdom.treasure.TreasureRoomGuard;
import kingdom.workers.FastMinerStrategy;
import kingdom.workers.SlowMinerStrategy;
import kingdom.workers.GemMineWorker;
import kingdom.workers.GemTransporter;
import kingdom.workers.Accountant;
import kingdom.workers.King;

public class MainPart3 {

    public static void main(String[] args) {
        Catalogue logger = Catalogue.getInstance();

        logger.log("=============================================================");
        logger.log("   STARTING ASSIGNMENT 4: KINGDOM GEM SIMULATION (PART 3)     ");
        logger.log("=============================================================");

        GemMine mine = new GemMine();
        GemDeposit deposit = new GemDeposit();

        TreasureRoom realTreasureRoom = new TreasureRoom();
        TreasureRoomDoor guardedDoor = new TreasureRoomGuard(realTreasureRoom);

        logger.log("System initialized. Spawning all concurrent simulation actors...");

        GemMineWorker fastWorker = new GemMineWorker(deposit, mine, new FastMinerStrategy());
        Thread fastMinerThread = new Thread(fastWorker, "Fast-Miner-Thread");

        GemMineWorker slowWorker = new GemMineWorker(deposit, mine, new SlowMinerStrategy());
        Thread slowMinerThread = new Thread(slowWorker, "Slow-Miner-Thread");

        GemTransporter transporter1 = new GemTransporter(deposit, guardedDoor);
        Thread transporterThread1 = new Thread(transporter1, "Transporter-1-Thread");

        GemTransporter transporter2 = new GemTransporter(deposit, guardedDoor);
        Thread transporterThread2 = new Thread(transporter2, "Transporter-2-Thread");

        Accountant accountant = new Accountant(guardedDoor);
        Thread accountantThread = new Thread(accountant, "Accountant-Thread");

        King king = new King(guardedDoor);
        Thread kingThread = new Thread(king, "King-Thread");

        fastMinerThread.start();
        slowMinerThread.start();
        transporterThread1.start();
        transporterThread2.start();
        accountantThread.start();
        kingThread.start();

        logger.log("All concurrent actors are running. Monitoring simulation for 20 seconds...");

        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            logger.log("Main thread interrupted.");
            Thread.currentThread().interrupt();
        }

        logger.log("=============================================================");
        logger.log("   SIMULATION ACTIVE - SHUTTING DOWN ROYAL SIMULATION INTERACTOR ");
        logger.log("=============================================================");

        fastMinerThread.interrupt();
        slowMinerThread.interrupt();
        transporterThread1.interrupt();
        transporterThread2.interrupt();
        accountantThread.interrupt();
        kingThread.interrupt();
    }
}