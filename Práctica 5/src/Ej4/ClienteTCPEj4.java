package Ej4;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTCPEj4 {
    public static void  main(String[] args){
        try(Socket s = new Socket("localhost",7777);) {
            Scanner sc = new Scanner(s.getInputStream());
            PrintWriter salida = new PrintWriter(s.getOutputStream(),true);
                salida.println("Hola servidor, soy el cliente: " + s.getRemoteSocketAddress());
                salida.println("FIN");

            System.out.println(sc.nextLine());
            System.out.println(sc.nextLine());
            sc.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
