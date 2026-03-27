// Bloque 4 - Caso real: Cliente del grupo de mensajería

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class WhatsappClient {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 5000);
        System.out.println("Conectado al grupo de WhatsApp!\n");

        PrintWriter    salida  = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingresa tu nombre: ");
        String nombre = teclado.nextLine();
        System.out.println("Escribe tus mensajes (escribe 'salir' para salir del grupo):\n");

        Thread receptor = new Thread(() -> {
            try {
                String mensajeRecibido;
                while ((mensajeRecibido = entrada.readLine()) != null) {
                    System.out.println("  [Grupo] " + mensajeRecibido);
                }
            } catch (IOException e) {
                System.out.println("Desconectado del servidor.");
            }
        });
        receptor.setDaemon(true);
        receptor.start();

        while (teclado.hasNextLine()) {
            String texto = teclado.nextLine();
            if (texto.equalsIgnoreCase("salir")) break;
            salida.println("[" + nombre + "]: " + texto);
        }

        socket.close();
        System.out.println("Saliste del grupo. ¡Hasta luego!");
    }
}
