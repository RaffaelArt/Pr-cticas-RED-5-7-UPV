import java.io.*;
import java.net.*;
import java.util.*;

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
            while (sc.hasNextLine()) {
                salida.println(sc.nextLine());
            }
        }catch (Exception e){throw new RuntimeException();}

    }
}
