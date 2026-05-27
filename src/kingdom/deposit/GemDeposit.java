package kingdom.deposit;

import kingdom.catalogue.Catalogue;
import kingdom.gem.Gem;

public class GemDeposit {

    private final MyArrayList<Gem> listAdaptee;

    private final int maxCapacity = 50;

    public GemDeposit() {
        this.listAdaptee = new MyArrayList<>();
    }

    public synchronized void put(Gem gem) {

        while (listAdaptee.size() >= maxCapacity) {
            try {
                Catalogue.getInstance().log("Deposit is FULL (" + listAdaptee.size() + "/" + maxCapacity + "). Worker is waiting...");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        listAdaptee.add(gem);
        Catalogue.getInstance().log("PRODUCED: " + gem.getName() + " [Deposit count: " + listAdaptee.size() + "/" + maxCapacity + "]");

        notifyAll();
    }

    public synchronized Gem take() {

        while (listAdaptee.isEmpty()) {
            try {
                Catalogue.getInstance().log("Deposit is EMPTY. Transporter is waiting for gems...");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }

        Gem gem = listAdaptee.remove(0);
        Catalogue.getInstance().log("CONSUMED: " + gem.getName() + " [Deposit count: " + listAdaptee.size() + "/" + maxCapacity + "]");

        notifyAll();
        return gem;
    }

    public synchronized int size() {
        return listAdaptee.size();
    }
}