// Bloque 3 - Ejercicio 7 (CLIENTE)
// Primero hay q ejecutar Ejercicio7_ServidorEco.java xd

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Ejercicio7_ClienteEco {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 6000);
        System.out.println("Conectado al servidor de eco.\n");

        PrintWriter    salida  = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String mensaje = "Hola desde Quillota";
        salida.println(mensaje);
        System.out.println("Enviado  : " + mensaje);

        String respuesta = entrada.readLine();
        System.out.println("Recibido : " + respuesta);

        socket.close();
    }
}
