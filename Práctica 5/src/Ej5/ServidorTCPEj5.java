package Ej5;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.Locale;
import java.util.Scanner;


/**EN ESTE SERVIDOR PODEMOS TENER VARIOS CLIENTES CONECTADOS DE FORMA SECUENCIAL
 * **/


class ServidorTCPEj5 {
    public static void main(String[] args){
        int puerto = 7777;

        try (ServerSocket ss = new ServerSocket(puerto)){
            System.out.println("Servidor con puerto: " + ss.getLocalPort() + "     SERVERSOCKET");
            System.out.println("Y con IP: " + ss.getInetAddress() + "       SERVERSOCKET\n");

            while (true){
                try (Socket s = ss.accept()){
                    s.setSoTimeout(10000);

                    System.out.println("Cliente conectado al servidor");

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
                        salida.println("=== SERVIDOR CALCULADORA TCP === ");
                        salida.println("Formato: <OPERACIÓN> <NUM1> <NUM2>");
                        salida.println("Operaciones soportadas: SUMA, RESTA, MULT, DIV, FIN");
                    String msg = null;
                    while (true) {
                        if (!sc.hasNextLine()){
                            IOException error = sc.ioException();
                            if (error instanceof SocketTimeoutException) {
                                System.out.println("Timeout del cliente, desconectando");
                                salida.println("Desconectado por timeout");
                            }else {
                                System.out.println("Conexión finalizada");
                                salida.println("Conexión finalizada");
                            }
                            break;
                        }else {
                            msg = sc.nextLine().trim();

                        String[] partes = msg.split("\\s+"); //esto sirve para almacenar en cada pos del array el operando, num1 y num2
                            if (msg.equalsIgnoreCase("FIN")) {
                                salida.println("Conexión finalizada");
                                break;
                            }
                            if (partes.length != 3){
                                salida.println("Error: Operación o formato incorrecto");
                                continue;
                            }
                            String operacion = partes[0].toUpperCase();
                            if (!partes[0].equals("SUMA") && !partes[0].equals("RESTA") &&
                                    !partes[0].equals("MULT") && !partes[0].equals("DIV")) {
                                salida.println("Error: Operación o formato incorrecto");
                                continue;
                            }

                        int num1;
                        int num2;
                            try {
                                num1 = Integer.parseInt(partes[1]);
                                num2 = Integer.parseInt(partes[2]);

                                switch (operacion) {
                                    case "SUMA":
                                        salida.println("RESULTADO: " + (num1 + num2));
                                        break;
                                    case "RESTA":
                                        salida.println("RESULTADO: " + (num1 - num2));
                                        break;
                                    case "MULT":
                                        salida.println("RESULTADO: " + (num1 * num2));
                                        break;
                                    case "DIV":
                                        if(num2 == 0){salida.println("Error: División por cero");}
                                        else {salida.println("RESULTADO: " + (num1 / num2));}
                                        break;
                                }
                            }catch (NumberFormatException e){salida.println("ERROR: Los operandos deben ser enteros");}


                        }

                    }
                    System.out.println("Socket cerrado, esperando nuevo cliente... \n");
                }catch (IOException e){
                    System.out.println("Error con el cliente: " + e.getMessage());
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
