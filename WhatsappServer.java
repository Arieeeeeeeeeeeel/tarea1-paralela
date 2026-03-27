// Bloque 4 - Caso real

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class WhatsappServer {

    private static List<PrintWriter> clientes = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        ServerSocket servidor = new ServerSocket(5000);
        System.out.println("Servidor de grupo iniciado en puerto 5000...");

        while (true) {
            Socket socket = servidor.accept();
            PrintWriter escritor = new PrintWriter(socket.getOutputStream(), true);

            synchronized (clientes) {
                clientes.add(escritor);
            }
            System.out.println("Nuevo miembro conectado. Total: " + clientes.size());

            new Thread(() -> escucharCliente(socket, escritor)).start();
        }
    }

    static void escucharCliente(Socket socket, PrintWriter escritorEmisor) {
        try {
            BufferedReader lector = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String mensaje;

            while ((mensaje = lector.readLine()) != null) {
                System.out.println("Mensaje: " + mensaje);
                broadcast(mensaje, escritorEmisor);
            }

        } catch (IOException e) {
            System.out.println("Un cliente se desconectó.");
        } finally {
            synchronized (clientes) {
                clientes.remove(escritorEmisor);
            }
            System.out.println("Cliente eliminado. Total: " + clientes.size());
            try { socket.close(); } catch (IOException e) {}
        }
    }

    static void broadcast(String mensaje, PrintWriter emisor) {
        List<PrintWriter> desconectados = new ArrayList<>();

        synchronized (clientes) {
            for (PrintWriter cliente : clientes) {
                if (cliente != emisor) {
                    cliente.println(mensaje);
                    if (cliente.checkError()) {
                        desconectados.add(cliente);
                    }
                }
            }
            clientes.removeAll(desconectados);
        }

        if (!desconectados.isEmpty()) {
            System.out.println("Se eliminaron " + desconectados.size() + " cliente(s) caído(s).");
        }
    }
}
