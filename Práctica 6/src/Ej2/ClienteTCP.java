package Ej2;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/***Creamos el socket
 * Luego el scanner y la salida
 * Luego arrancamos el hilo para que muestre por pantalla lo que escribamos
 * El Cliente solo lo envia, pero no lo muestra por pantalla
 * El hilo es quien imprime en la terminal*/

public class ClienteTCP {
    public static void main(String[] args) throws IOException {
        int port = 7777;

        try (Socket s = new Socket("localhost", port)) {
            Scanner sc = new Scanner(System.in);
            PrintWriter salida = new PrintWriter(s.getOutputStream(),true); //System.out para escribir lo que yo quiera

            HiloA hiloLector = new HiloA(s);
            hiloLector.start();

            String msg;
            while (sc.hasNextLine()) {
                msg = sc.nextLine();
                salida.println(msg);
                if (msg.equalsIgnoreCase("quit")) {
                    break;
                }
            }
        }

    }
}
