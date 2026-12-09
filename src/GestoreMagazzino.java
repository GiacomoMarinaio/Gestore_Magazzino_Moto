import java.util.ArrayList;
import java.util.List;

public class GestoreMagazzino {
    private final List<Moto> storico = new ArrayList<>();
    private Moto motoCorrente = null;
    private boolean libero = true;

    /** Chiamato dai clienti: attende che il magazzino sia libero, poi deposita la moto. */
    public synchronized void addMoto(Moto m) throws InterruptedException {
        while (!libero) {
            wait();
        }
        motoCorrente = m;
        libero = false;
        System.out.println("[CLIENTE] " + m.getProprietario() + " porta in riparazione: " + m);
        notifyAll();
    }

    /** Chiamato dal meccanico: attende una moto, la ripara, poi libera il magazzino. */
    public synchronized void riparaMoto(String nomeMeccanico) throws InterruptedException {
        while (libero) {
            wait();
        }
        System.out.println("   [MECCANICO " + nomeMeccanico + "] inizio riparazione: " + motoCorrente);
        Thread.sleep(1000);
        storico.add(motoCorrente);
        System.out.println("   [MECCANICO " + nomeMeccanico + "] finito: " + motoCorrente);
        motoCorrente = null;
        libero = true;
        notifyAll();
    }

    public synchronized List<Moto> getStorico() {
        return new ArrayList<>(storico);
    }
}