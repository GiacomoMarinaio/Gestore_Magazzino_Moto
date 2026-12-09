import java.util.List;

public class Cliente implements Runnable {
    private final String nome;
    private final List<Moto> moto;
    private final GestoreMagazzino gestore;

    public Cliente(String nome, List<Moto> moto, GestoreMagazzino gestore) {
        this.nome = nome;
        this.moto = moto;
        this.gestore = gestore;
    }

    public String getNome() { return nome; }

    @Override
    public void run() {
        try {
            for (Moto m : moto) {
                gestore.addMoto(m);
                Thread.sleep((long) (Math.random() * 500));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
