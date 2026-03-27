// Bloque 1 - Ejercicio 1

public class Ejercicio1_SensorTemperatura {

    public static void main(String[] args) {

        System.out.println("Planta iniciada\n");

        for (int i = 1; i <= 10; i++) {
            final int idSensor = i;

            Thread sensor = new Thread(() -> {
                System.out.println("Sensor " + idSensor + " iniciado.");

                while (true) {
                    double temperatura = 50 + Math.random() * 70;

                    System.out.printf("Sensor %d: %.1f°C%n", idSensor, temperatura);

                    if (temperatura > 100) {
                        System.out.printf("Sensor %d detenido por sobrecalentamiento: %.1f°C%n", idSensor, temperatura);
                        break;
                    }

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            });

            sensor.setName("Sensor-" + i);
            sensor.start();
        }
    }
}
