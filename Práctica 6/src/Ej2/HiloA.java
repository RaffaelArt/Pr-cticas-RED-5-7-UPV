package Ej2;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.net.*;
/**HILO LECTOR**/
/**Empezamos cogiendo el Socket
 * Luego creamos el scanner, si tiene linea, la mostramos por pantalla**/


public class HiloA extends Thread {
    Socket client;
    public HiloA (Socket s){
        this.client = s;
    }

    public void run(){
        try {
            Scanner sc = new Scanner(client.getInputStream());
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        }catch (IOException e){
            if (!client.isClosed()) {
                System.out.println("Error leyendo del servidor: " + e.getMessage());
            }
        }
    }
}
