package kingdom.treasure;

import kingdom.catalogue.Catalogue;
import kingdom.gem.Gem;

import java.util.List;

public class TreasureRoomGuard implements TreasureRoomDoor {

    private final TreasureRoom realRoom;

    private int activeReaders = 0;
    private int activeWriters = 0;
    private int waitingWriters = 0;

    public TreasureRoomGuard(TreasureRoom realRoom) {
        this.realRoom = realRoom;
    }

    @Override
    public synchronized void acquireReadAccess() throws InterruptedException {
        Catalogue.getInstance().log("[Guard] Accountant wants to READ. Waiting writers count: " + waitingWriters);

        while (activeWriters > 0 || waitingWriters > 0) {
            Catalogue.getInstance().log("[Guard] Reader is waiting in line... (Active Writer: "
                    + activeWriters + ", Waiting Writers: " + waitingWriters + ")");
            wait();
        }

        activeReaders++;
        Catalogue.getInstance().log("[Guard] READ ACCESS GRANTED. Active Readers: " + activeReaders);
    }

    @Override
    public synchronized void releaseReadAccess() {
        activeReaders--;
        Catalogue.getInstance().log("[Guard] Reader released read access. Active Readers: " + activeReaders);

        if (activeReaders == 0) {
            notifyAll();
        }
    }

    @Override
    public synchronized void acquireWriteAccess() throws InterruptedException {
        Catalogue.getInstance().log("[Guard] Worker/King wants to WRITE. Active Readers: " + activeReaders);
        waitingWriters++;

        try {
            while (activeReaders > 0 || activeWriters > 0) {
                Catalogue.getInstance().log("[Guard] Writer is waiting in line... (Active Readers: "
                        + activeReaders + ", Active Writer: " + activeWriters + ")");
                wait();
            }
        } catch (InterruptedException e) {
            waitingWriters--;
            throw e;
        }

        waitingWriters--;
        activeWriters++;
        Catalogue.getInstance().log("[Guard] WRITE ACCESS GRANTED. Active Writers: " + activeWriters);
    }

    @Override
    public synchronized void releaseWriteAccess() {
        activeWriters--;
        Catalogue.getInstance().log("[Guard] Writer released write access. Active Writers: " + activeWriters);

        notifyAll();
    }

    @Override
    public void addGem(Gem gem) {
        if (activeWriters <= 0) {
            throw new IllegalStateException("Security Breach: Attempted to add gem without acquiring WRITE access!");
        }
        realRoom.addGem(gem);
    }

    @Override
    public Gem removeGem() {
        if (activeWriters <= 0) {
            throw new IllegalStateException("Security Breach: Attempted to remove gem without acquiring WRITE access!");
        }
        return realRoom.removeGem();
    }

    @Override
    public List<Gem> getAllGems() {
        if (activeReaders <= 0 && activeWriters <= 0) {
            throw new IllegalStateException("Security Breach: Attempted to view gems without acquiring READ/WRITE access!");
        }
        return realRoom.getAllGems();
    }
}