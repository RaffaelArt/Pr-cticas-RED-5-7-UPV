import java.net.*;
import java.io.*;
import java.util.*;

public class ClienteTCP {
    public static void  main(String[] args){
        try(Socket s = new Socket("localhost",7777);) {
            Scanner sc = new Scanner(s.getInputStream());
            PrintWriter salida = new PrintWriter(s.getOutputStream(),true);
                salida.println("Hola servidor, soy el cliente: " + s.getRemoteSocketAddress());
            System.out.println(sc.nextLine());

            sc.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
