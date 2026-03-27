// Bloque 1 - Ejercicio 3
// .run()   → ejecuta en el hilo ACTUAL (main), secuencial
// .start() → crea un NUEVO hilo, paralelo

public class Ejercicio3_StartVsRun {

    public static void main(String[] args) {

        System.out.println("Usando .run():");

        Thread tarea1 = new Thread(() -> {
            System.out.println("Tarea 1 en hilo: " + Thread.currentThread().getName());
        });

        Thread tarea2 = new Thread(() -> {
            System.out.println("Tarea 2 en hilo: " + Thread.currentThread().getName());
        });

        Thread tarea3 = new Thread(() -> {
            System.out.println("Tarea 3 en hilo: " + Thread.currentThread().getName());
        });

        tarea1.run();
        tarea2.run();
        tarea3.run();

        System.out.println("\nUsando .start():");

        Thread tarea4 = new Thread(() -> {
            System.out.println("Tarea 1 en hilo: " + Thread.currentThread().getName());
        });

        Thread tarea5 = new Thread(() -> {
            System.out.println("Tarea 2 en hilo: " + Thread.currentThread().getName());
        });

        Thread tarea6 = new Thread(() -> {
            System.out.println("Tarea 3 en hilo: " + Thread.currentThread().getName());
        });

        tarea4.start();
        tarea5.start();
        tarea6.start();
    }
}
