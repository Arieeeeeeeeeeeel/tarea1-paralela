// Bloque 1 - Ejercicio 2

import java.util.Random;

public class Ejercicio2_CarreraRuta64 {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Carrera Quillota - Viña del Mar, parten!");

        Random aleatorio = new Random();

        Thread auto = new Thread(() -> {
            int tiempo = 1000 + aleatorio.nextInt(3000);
            try {
                Thread.sleep(tiempo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Auto llegó en " + tiempo + " ms");
        });

        Thread moto = new Thread(() -> {
            int tiempo = 1000 + aleatorio.nextInt(3000);
            try {
                Thread.sleep(tiempo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Moto llegó en " + tiempo + " ms");
        });

        Thread camion = new Thread(() -> {
            int tiempo = 1000 + aleatorio.nextInt(3000);
            try {
                Thread.sleep(tiempo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Camión llegó en " + tiempo + " ms");
        });

        auto.start();
        moto.start();
        camion.start();

        auto.join();
        moto.join();
        camion.join();

        System.out.println("Todos llegaron a la meta.");
    }
}
