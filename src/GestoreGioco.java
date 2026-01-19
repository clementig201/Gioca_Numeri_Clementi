import java.util.Random;

public class GestoreGioco {
    private int numeroVincente;
    private boolean giocoFinito;
    private Giocatore vincitore;

    public GestoreGioco() {
        Random random = new Random();
        this.numeroVincente = random.nextInt(10) + 1; // Numero tra 1 e 10
        this.giocoFinito = false;
        System.out.println("Numero vincente generato: " + numeroVincente + "\n");
    }

    public synchronized boolean verifica(int n, Giocatore giocatore) {
        if (giocoFinito) {
            return false;
        }

        if (numeroVincente == n) {
            giocoFinito = true;
            vincitore = giocatore;
            return true;
        }

        return false;
    }

    public synchronized boolean isGiocoFinito() {
        return giocoFinito;
    }

    public Giocatore getVincitore() {
        return vincitore;
    }
}