package Ej3;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**EN ESTE SERVIDOR PODEMOS TENER VARIOS CLIENTES CONECTADOS DE FORMA SECUENCIAL
 * **/


class ServidorTCPEj3 {
    public static void main(String[] args){
        int puerto = 7777;
        int i = 1;

        try (ServerSocket ss = new ServerSocket(puerto)){
            System.out.println("Servidor con puerto: " + ss.getLocalPort() + "     SERVERSOCKET");
            System.out.println("Y con IP: " + ss.getInetAddress() + "       SERVERSOCKET\n");

            while (true){
                try (Socket s = ss.accept()){
                    System.out.println("IP remota del cliente: " + s.getInetAddress() + "SOCKET");
                    System.out.println("Puerto remoto del cliente: " + s.getPort() + "SOCKET");
                    System.out.println("IP local del cliente: " + s.getLocalAddress() + "SOCKET");
                    System.out.println("Puerto local del cliente: " + s.getLocalPort() + "SOCKET");


                    Scanner sc = new Scanner(s.getInputStream());
                    PrintWriter salida = new PrintWriter(s.getOutputStream(),true);
                        salida.println("Bienvenido cliente " + i);
                        i++;
                    String msg = null;
                    while (true) {
                      if (sc.hasNextLine()){msg = sc.nextLine();}
                      else {break;}
                        salida.println(msg);
                        System.out.println(msg);
                            if (msg.equals("FIN") || msg.isEmpty()) {
                                System.out.println("Cliente desconectado");
                                i--;
                            break;
                            }
                    }

                }catch (IOException e){
                    System.out.println("Error con el cliente: " + e.getMessage());
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
