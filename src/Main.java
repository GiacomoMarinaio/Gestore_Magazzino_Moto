import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestoreMagazzino gestore = new GestoreMagazzino();

        String[] nomi = {"Mario", "Luca", "Anna"};
        String[] modelli = {"Ducati Monster", "Yamaha R6", "Honda CB500", "Vespa GTS"};
        List<Thread> thread = new ArrayList<>();
        int totale = 0;

        for (String nome : nomi) {
            List<Moto> moto = new ArrayList<>();
            for (int i = 0; i < 2; i++) {
                moto.add(new Moto("T" + (100 + totale), modelli[totale % modelli.length], nome));
                totale++;
            }
            thread.add(new Thread(new Cliente(nome, moto, gestore), "Cliente-" + nome));
        }

        Thread meccanico = new Thread(new Meccanico("IT12345678901", gestore, totale), "Meccanico");

        meccanico.start();
        thread.forEach(Thread::start);

        for (Thread t : thread) t.join();
        meccanico.join();

        System.out.println("\n=== STORICO MOTO RIPARATE ===");
        gestore.getStorico().forEach(m -> System.out.println(" - " + m));
    }
}