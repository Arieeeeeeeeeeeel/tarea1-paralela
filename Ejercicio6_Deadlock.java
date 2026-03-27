// Bloque 2 - Ejercicio 6
// VERSIÓN 1: Deadlock — orden inverso de recursos → bloqueo mutuo
// VERSIÓN 2: Sin Deadlock — mismo orden de recursos → sin bloqueo

public class Ejercicio6_Deadlock {

    static Object grua    = new Object();
    static Object scanner = new Object();

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Con deadlock (se congela ~2s):\n");

        // daemon=true para que el JVM no quede bloqueado forever
        Thread operario1 = new Thread(() -> {
            synchronized (grua) {
                System.out.println("Operario 1: tomó la grúa, espera el escáner...");
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }

                synchronized (scanner) {
                    System.out.println("Operario 1: tiene ambos recursos");
                }
            }
        });

        Thread operario2 = new Thread(() -> {
            synchronized (scanner) { // Orden inverso → genera deadlock
                System.out.println("Operario 2: tomó el escáner, espera la grúa...");
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }

                synchronized (grua) {
                    System.out.println("Operario 2: tiene ambos recursos");
                }
            }
        });

        operario1.setDaemon(true);
        operario2.setDaemon(true);
        operario1.start();
        operario2.start();

        Thread.sleep(2000);
        System.out.println("\nDeadlock! Ningún operario puede avanzar.\n");

        System.out.println("Sin deadlock (mismo orden de recursos):\n");

        Thread operario3 = new Thread(() -> {
            synchronized (grua) {
                System.out.println("Operario 1: tomó la grúa");
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }

                synchronized (scanner) {
                    System.out.println("Operario 1: tomó el escáner, listo");
                }
            }
        });

        Thread operario4 = new Thread(() -> {
            synchronized (grua) {
                System.out.println("Operario 2: tomó la grúa");
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }

                synchronized (scanner) {
                    System.out.println("Operario 2: tomó el escáner, listo");
                }
            }
        });

        operario3.start();
        operario4.start();
        operario3.join();
        operario4.join();

        System.out.println("\nAmbos operarios terminaron.");
    }
}
