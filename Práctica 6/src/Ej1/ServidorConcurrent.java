package Ej1;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class ServidorConcurrent {
     public static void main(String[] args) throws IOException, UnknownHostException {
        int port = 7777;
        int contador = 0;
        try(ServerSocket ss = new ServerSocket(port);) {
            System.out.println("Servidor Iniciado, esperando cliente...");
            while (true) {
                try{
                    Socket s = ss.accept();
                    System.out.println("Conectando...");
                        Servei servEco = new Servei(s);
                        servEco.setName("Cliente " + contador);
                        servEco.start();
                        contador++;
                }catch(Exception e){System.out.println("No ha sido posible conectar al cliente con el servidor");}
            }
        }
    }
}
