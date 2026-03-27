// Bloque 3 - Ejercicio 7 (SERVIDOR)
//  primero ejecutar este archivo, dps ejecutar Ejercicio7_ClienteEco.java

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Ejercicio7_ServidorEco {

    public static void main(String[] args) throws IOException {

        ServerSocket servidor = new ServerSocket(6000);
        System.out.println("Servidor de eco en puerto 6000, esperando clientes...");

        while (true) {
            Socket clienteSocket = servidor.accept();
            System.out.println("Nuevo cliente conectado desde: " + clienteSocket.getInetAddress());
            new Thread(() -> atenderCliente(clienteSocket)).start();
        }
    }

    
    static void atenderCliente(Socket socket) {
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter   salida  = new PrintWriter(socket.getOutputStream(), true);

            String mensaje = entrada.readLine();

            if (mensaje != null) {
                String invertido = new StringBuilder(mensaje).reverse().toString();
                System.out.println("Recibido: \"" + mensaje + "\" → Enviando: \"" + invertido + "\"");
                salida.println(invertido);
            }

            socket.close();
        } catch (IOException e) {
            System.out.println("Error con cliente: " + e.getMessage());
        }
    }
}
