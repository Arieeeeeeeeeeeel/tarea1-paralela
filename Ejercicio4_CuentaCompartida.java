// Bloque 2 - Ejercicio 4

public class Ejercicio4_CuentaCompartida {

    static int saldo = 1000;

    static void retirarSinSync(String persona, int monto) {
        System.out.println(persona + " quiere retirar $" + monto + ", saldo: $" + saldo);

        if (saldo >= monto) {
            try { Thread.sleep(50); } catch (InterruptedException e) {}
            saldo = saldo - monto;
            System.out.println(persona + " retiró $" + monto + ", saldo restante: $" + saldo);
        } else {
            System.out.println(persona + " no pudo retirar, saldo insuficiente");
        }
    }

    static synchronized void retirarConSync(String persona, int monto) {
        System.out.println(persona + " quiere retirar $" + monto + ", saldo: $" + saldo);

        if (saldo >= monto) {
            try { Thread.sleep(50); } catch (InterruptedException e) {}
            saldo = saldo - monto;
            System.out.println(persona + " retiró $" + monto + ", saldo restante: $" + saldo);
        } else {
            System.out.println(persona + " no pudo retirar, saldo insuficiente");
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Sin synchronized:");
        saldo = 1000;

        Thread habitante1 = new Thread(() -> retirarSinSync("Habitante 1", 800));
        Thread habitante2 = new Thread(() -> retirarSinSync("Habitante 2", 800));

        habitante1.start();
        habitante2.start();
        habitante1.join();
        habitante2.join();

        System.out.println("Saldo final: $" + saldo);

        System.out.println("\nCon synchronized:");
        saldo = 1000;

        Thread habitante3 = new Thread(() -> retirarConSync("Habitante 1", 800));
        Thread habitante4 = new Thread(() -> retirarConSync("Habitante 2", 800));

        habitante3.start();
        habitante4.start();
        habitante3.join();
        habitante4.join();

        System.out.println("Saldo final: $" + saldo);
    }
}
