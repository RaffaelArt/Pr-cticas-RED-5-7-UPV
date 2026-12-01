package Ej1;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Servei extends Thread {
    Socket client;
    public Servei (Socket s){
        client = s;
    }


    /**En el run va el codigo que va a ejecutar el server para hablar con el cliente**/
    public void run() {

        try {
            Scanner sc = new Scanner(client.getInputStream());
            PrintWriter salida = new PrintWriter(client.getOutputStream(),true);
            System.out.println("Cliente conectado al hilo " + Thread.currentThread().getName());

            String msg;
            while (sc.hasNextLine()) {
                msg = sc.nextLine();
                salida.println(msg);
                if (msg.equals("FIN")) {
                    break;
                }
            }
            System.out.println(Thread.currentThread().getName() + " finalizado");
            client.close();
        }catch (Exception e){System.out.println("No ha sido posible conectar al servidor");}

    }
}
