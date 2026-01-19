import java.util.Random;

public class Giocatore extends Thread {
    private String nome;
    private GestoreGioco gestore;

    public Giocatore(String nome, GestoreGioco gestore) {
        this.nome = nome;
        this.gestore = gestore;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void run() {
        System.out.println("Sono il giocatore " + nome + " e sto iniziando a giocare");

        Random random = new Random();

        while (!gestore.isGiocoFinito()) {
            int numeroScelto = random.nextInt(10) + 1; // Numero tra 1 e 10

            System.out.println(nome + " estrae il numero: " + numeroScelto);

            if (gestore.verifica(numeroScelto, this)) {
                System.out.println(nome + " HA VINTO!");
                break;
            }

            try {
                sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Errore nella transizione da RUNNING a SLEEPING");
                break;
            }
        }

        System.out.println(nome + " esce dal gioco");
    }
}