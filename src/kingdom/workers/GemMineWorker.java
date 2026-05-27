package kingdom.workers;

import kingdom.catalogue.Catalogue;
import kingdom.deposit.GemDeposit;
import kingdom.gem.Gem;
import kingdom.gem.GemMine;

public class GemMineWorker implements Runnable {

    private final GemDeposit deposit;
    private final GemMine mine;
    private MiningStrategy strategy;

    public GemMineWorker(GemDeposit deposit, GemMine mine, MiningStrategy strategy) {
        this.deposit = deposit;
        this.mine = mine;
        this.strategy = strategy;
    }

    public void setStrategy(MiningStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void run() {
        Catalogue.getInstance().log("Worker started mining.");

        while (!Thread.currentThread().isInterrupted()) {

            Gem gem = strategy.mine(mine);

            if (gem != null) {

                deposit.put(gem);
            }
        }
    }
}