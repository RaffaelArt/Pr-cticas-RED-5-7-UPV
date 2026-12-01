package Ej5;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTCPEj5SinFin {
    public static void  main(String[] args){
        try(Socket s = new Socket("localhost",7777);) {
            Scanner sc = new Scanner(s.getInputStream());
            PrintWriter salida = new PrintWriter(s.getOutputStream(),true);

            salida.println("SUMA 1 2");
            //salida.println("FIN");

            while(sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }

            sc.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
