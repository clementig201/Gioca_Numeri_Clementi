public class GiocaNumeri {
    public static void main(String[] args) {
        System.out.println("INIZIA IL GIOCO\n");

        GestoreGioco gestore = new GestoreGioco();

        Giocatore g1 = new Giocatore("Alessandro", gestore);
        Giocatore g2 = new Giocatore("Federico", gestore);
        Giocatore g3 = new Giocatore("Giulia", gestore);

        g1.start();
        g2.start();
        g3.start();

        try {
            g1.join();
            g2.join();
            g3.join();
        } catch (InterruptedException e) {
            System.err.println("Errore nella transizione da RUNNING a WAITING del thread main");
        }

        System.out.println("\nIL GIOCO E' FINITO");
        System.out.println("\nRISULTATI:");
        if (gestore.getVincitore() != null) {
            System.out.println("\nVincitore: " + gestore.getVincitore().getNome());
        }
    }
}