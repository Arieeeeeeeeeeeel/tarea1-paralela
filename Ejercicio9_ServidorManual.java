// Bloque 3 - Ejercicio 9 (SERVIDOR)

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Ejercicio9_ServidorManual {

    public static void main(String[] args) throws IOException {

        ServerSocket servidor = new ServerSocket(8000);
        System.out.println("Servidor de manual en puerto 8000, esperando cliente...");

        Socket clienteSocket = servidor.accept();
        System.out.println("Cliente conectado desde sucursal remota.");

        PrintWriter salida = new PrintWriter(clienteSocket.getOutputStream(), true);

        try (BufferedReader archivo = new BufferedReader(new FileReader("manual_procedimientos.txt"))) {
            String linea;
            while ((linea = archivo.readLine()) != null) {
                salida.println(linea);
                System.out.println("Enviando: " + linea);
                Thread.sleep(100);
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: No se encontró el archivo manual_procedimientos.txt");
            salida.println("ERROR: Manual no encontrado en el servidor.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        salida.println("FIN_TRANSMISION");
        System.out.println("\nManual enviado completamente.");

        clienteSocket.close();
        servidor.close();
    }
}
