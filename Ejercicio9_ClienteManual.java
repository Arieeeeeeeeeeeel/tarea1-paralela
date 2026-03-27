// Bloque 3 - Ejercicio 9 (CLIENTE)
// primero ejecutar Ejercicio9_ServidorManual.java xd

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class Ejercicio9_ClienteManual {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 8000);
        System.out.println("Recibiendo manual...");

        BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String linea;
        while ((linea = entrada.readLine()) != null) {
            if (linea.equals("FIN_TRANSMISION")) break;
            System.out.println(linea);
        }

        System.out.println("Manual recibido.");

        socket.close();
    }
}
