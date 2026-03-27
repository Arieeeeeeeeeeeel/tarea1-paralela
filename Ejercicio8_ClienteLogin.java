// Bloque 3 - Ejercicio 8 (CLIENTE)
// admin:1234 (válido) o admin:mal (inválido)

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Ejercicio8_ClienteLogin {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 7000);

        PrintWriter    salida  = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingresa tu usuario: ");
        String usuario = teclado.nextLine();

        System.out.print("Ingresa tu contraseña: ");
        String password = teclado.nextLine();

        String credenciales = usuario + ":" + password;
        salida.println(credenciales);
        System.out.println("Credenciales enviadas: " + credenciales);

        String respuesta = entrada.readLine();
        if ("OK".equals(respuesta)) {
            System.out.println("Acceso concedido. Bienvenido al sistema municipal.");
        } else {
            System.out.println("Acceso denegado. Credenciales incorrectas.");
        }

        socket.close();
    }
}
