public class Meccanico implements Runnable {
    private final String partitaIva;
    private final GestoreMagazzino gestore;
    private final int motoDaRiparare;

    public Meccanico(String partitaIva, GestoreMagazzino gestore, int motoDaRiparare) {
        this.partitaIva = partitaIva;
        this.gestore = gestore;
        this.motoDaRiparare = motoDaRiparare;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < motoDaRiparare; i++) {
                gestore.riparaMoto(partitaIva);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}