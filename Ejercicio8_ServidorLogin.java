// Bloque 3 - Ejercicio 8 (SERVIDOR)
// primero ejecutar este archivo, luego ejecutar Ejercicio8_ClienteLogin.java

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Ejercicio8_ServidorLogin {

    public static void main(String[] args) throws IOException {

        ServerSocket servidor = new ServerSocket(7000);
        System.out.println("Servidor de login en puerto 7000, esperando clientes...");

        while (true) {
            Socket clienteSocket = servidor.accept();
            System.out.println("Cliente intentando conectarse...");
            new Thread(() -> manejarLogin(clienteSocket)).start();
        }
    }

    static void manejarLogin(Socket socket) {
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter    salida  = new PrintWriter(socket.getOutputStream(), true);

            String credenciales = entrada.readLine();
            System.out.println("Credenciales recibidas: " + credenciales);

            if (credenciales != null && credenciales.contains(":")) {
                String[] partes  = credenciales.split(":", 2);
                String usuario   = partes[0];
                String password  = partes[1];

                if (verificarCredenciales(usuario, password)) {
                    salida.println("OK");
                    System.out.println("Login exitoso para: " + usuario);
                } else {
                    salida.println("ERROR");
                    System.out.println("Login fallido para: " + usuario);
                }
            } else {
                salida.println("ERROR");
                System.out.println("Formato inválido recibido.");
            }

            socket.close();

        } catch (IOException e) {
            System.out.println("Cliente desconectado abruptamente: " + e.getMessage());
        }
    }

    static boolean verificarCredenciales(String usuario, String password) {
        if (usuario.equals("admin")   && password.equals("1234"))    return true;
        if (usuario.equals("usuario") && password.equals("pass123")) return true;
        return false;
    }
}
