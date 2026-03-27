// Bloque 2 - Ejercicio 5

public class Ejercicio5_ContadorVotos {

    static int votosSinSync = 0;
    static int votosConSync = 0;

    // Sin sincronización — puede haber pérdida de votos (++ no es atómica)
    static void votarSinProteccion() {
        votosSinSync++;
    }

    // Con sincronización — solo un hilo puede votar a la vez
    static synchronized void votarConProteccion() {
        votosConSync++;
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Sin protección:");

        Thread[] hilosSinSync = new Thread[100];
        for (int i = 0; i < 100; i++) {
            hilosSinSync[i] = new Thread(() -> votarSinProteccion());
            hilosSinSync[i].start();
        }

        for (Thread hilo : hilosSinSync) {
            hilo.join();
        }

        System.out.println("Votos: " + votosSinSync + " (puede ser menos de 100)");

        System.out.println("\nCon synchronized:");

        Thread[] hilosConSync = new Thread[100];
        for (int i = 0; i < 100; i++) {
            hilosConSync[i] = new Thread(() -> votarConProteccion());
            hilosConSync[i].start();
        }

        for (Thread hilo : hilosConSync) {
            hilo.join();
        }

        System.out.println("Votos: " + votosConSync + " (siempre es 100)");
    }
}
