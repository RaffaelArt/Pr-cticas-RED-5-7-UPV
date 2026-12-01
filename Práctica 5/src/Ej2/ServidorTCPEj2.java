package Ej2;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**EN ESTE SERVIDOR PODEMOS TENER VARIOS CLIENTES CONECTADOS DE FORMA SECUENCIAL
 *eso significa que si se conecta un cliente que no envia nada(System.in) -> el proximo que se conecte tendrá
 * que esperar a que se acabe el cliente de delante suya
 * **/


class ServidorTCPEj2 {
    public static void main(String[] args){
        int puerto = 7777;
        int i = 1;

        try (ServerSocket ss = new ServerSocket(puerto)){
            System.out.println("Servidor escuchando en el puerto " + puerto);

            while (true){
                try (Socket s = ss.accept()){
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
