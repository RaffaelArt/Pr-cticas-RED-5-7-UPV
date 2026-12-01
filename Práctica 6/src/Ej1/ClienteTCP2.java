package Ej1;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTCP2 {
    public static void main(String[] args) throws IOException {
        int port = 7777;

        try (Socket s = new Socket("localhost", port)) {
            Scanner sc = new Scanner(System.in);
            Scanner sc2 = new Scanner(s.getInputStream());
            PrintWriter salida = new PrintWriter(s.getOutputStream(),true); //System.out para escribir lo que yo quiera

            String msg;
            while(sc.hasNextLine()) {
                msg = sc.nextLine();
                salida.println(msg);    //enviamos al server lo que escribimos nosotros
                System.out.println(sc2.nextLine()); //imprimimos lo que nos devuelve
                if (msg.equals("FIN")) {break;}
            }
        }

    }
}
