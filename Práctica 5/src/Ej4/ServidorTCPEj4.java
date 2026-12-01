package Ej4;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Scanner;

/**EN ESTE SERVIDOR PODEMOS TENER VARIOS CLIENTES CONECTADOS DE FORMA SECUENCIAL
 * **/


class ServidorTCPEj4 {
    public static void main(String[] args){
        int puerto = 7777;
        int i = 1;

        try (ServerSocket ss = new ServerSocket(puerto)){
            System.out.println("Servidor con puerto: " + ss.getLocalPort() + "     SERVERSOCKET");
            System.out.println("Y con IP: " + ss.getInetAddress() + "       SERVERSOCKET\n");

            while (true){
                try (Socket s = ss.accept()){
                    s.setSoTimeout(5000);

                    System.out.println("IP remota del cliente: " + s.getInetAddress() + " SOCKET");
                    System.out.println("Puerto remoto del cliente: " + s.getPort() + " SOCKET");
                    System.out.println("IP local del cliente: " + s.getLocalAddress() + " SOCKET");
                    System.out.println("Puerto local del cliente: " + s.getLocalPort() + " SOCKET \n");

                    /**Para poder hacer la comprobacion de si la linea siguiente tiene algo, se hace un if de hasNextLine.
                     * Luego tenemos que crear un objeto IOException que sea una sc.ioException, que es del Scanner
                     * Comprobamos si es el objeto excepcion está instanciado del SocketTimeou, es decir, es un error de Timeout y no de que se haya desconectado
                     * Si se cumple, le decimos que el cliente se desconecta por demasiado tiempo de espera
                     * Si no se cumple, lo desconectamos y imprimimos que se ha desconectado a secas**/

                    Scanner sc = new Scanner(s.getInputStream());
                    PrintWriter salida = new PrintWriter(s.getOutputStream(),true);
                        salida.println("Bienvenido cliente " + i);
                        i++;
                    String msg = null;
                    while (true) {
                        if (!sc.hasNextLine()){
                            IOException error = sc.ioException();
                            if (error instanceof SocketTimeoutException) {
                                System.out.println("Timeout del cliente, desconectando");
                            }else {
                                System.out.println("Desconectado");
                            }
                            break;
                        }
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
