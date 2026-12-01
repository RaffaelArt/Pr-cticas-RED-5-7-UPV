import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ServidorConcurrent {
     public static void main(String[] args) throws IOException, UnknownHostException {
        int port = 7777;
        int contador = 0;
        try(ServerSocket ss = new ServerSocket(port);) {
            while (true) {
                try(Socket s = ss.accept();) {
                    Servei servEco = new Servei(s);
                        servEco.setName("Cliente " + contador);
                            contador++;

                    System.out.println("Cliente conectado, redirigiendo a un hilo");
                    Scanner sc = new Scanner(s.getInputStream());
                    PrintWriter salida = new PrintWriter(s.getOutputStream(),true);
                        salida.println("Se ha conectado al servidor");

                    Servei C1 = new Servei(s); //servei = Hilo
                    C1.start(); //con esto lo enviamos al hilo ya, el nombre lo hemos puesto arriba

                    while (!sc.nextLine().equals("FIN")){
                        salida.println(sc.nextLine());
                    }
                }
            }
        }
    }
}
