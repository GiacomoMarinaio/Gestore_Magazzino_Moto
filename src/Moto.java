/** Risorsa condivisa: la moto da riparare. */
public class Moto {
    private final String targa;
    private final String modello;
    private final String proprietario;

    public Moto(String targa, String modello, String proprietario) {
        this.targa = targa;
        this.modello = modello;
        this.proprietario = proprietario;
    }

    public String getTarga() { return targa; }
    public String getModello() { return modello; }
    public String getProprietario() { return proprietario; }

    @Override
    public String toString() {
        return modello + " [" + targa + "] di " + proprietario;
    }
}