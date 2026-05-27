package kingdom.core;

import kingdom.catalogue.Catalogue;
import kingdom.deposit.GemDeposit;
import kingdom.gem.GemMine;
import kingdom.workers.FastMinerStrategy;
import kingdom.workers.SlowMinerStrategy;
import kingdom.workers.GemMineWorker;
import kingdom.workers.GemTransporter;

public class MainPart1And2 {

    public static void main(String[] args) {

        Catalogue logger = Catalogue.getInstance();


        logger.log("   STARTING ASSIGNMENT 4: KINGDOM GEM SIMULATION (PART 1 & 2)  ");


        GemMine mine = new GemMine();
        GemDeposit deposit = new GemDeposit();

        logger.log("Resources initialized. Spawning miner and transporter threads...");

        GemMineWorker fastWorker = new GemMineWorker(deposit, mine, new FastMinerStrategy());
        Thread fastMinerThread = new Thread(fastWorker, "Fast-Miner-Thread");

        GemMineWorker slowWorker = new GemMineWorker(deposit, mine, new SlowMinerStrategy());
        Thread slowMinerThread = new Thread(slowWorker, "Slow-Miner-Thread");

        GemTransporter transporter1 = new GemTransporter(deposit);
        Thread transporterThread1 = new Thread(transporter1, "Transporter-1-Thread");

        GemTransporter transporter2 = new GemTransporter(deposit);
        Thread transporterThread2 = new Thread(transporter2, "Transporter-2-Thread");

        fastMinerThread.start();
        slowMinerThread.start();
        transporterThread1.start();
        transporterThread2.start();

        logger.log("All concurrent threads have been launched. Monitoring execution...");

        try {

            Thread.sleep(15000);
        } catch (InterruptedException e) {
            logger.log("Main execution driver was interrupted.");
            Thread.currentThread().interrupt();
        }

        logger.log("   SIMULATION ACTIVE - SHUTTING DOWN MAIN INTERACTOR         ");

        fastMinerThread.interrupt();
        slowMinerThread.interrupt();
        transporterThread1.interrupt();
        transporterThread2.interrupt();
    }
}