package Ej1;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**Primero intentas crear el ServerSocket
 * Si se crea, mientras no se pare, intentamos aceptar una peticion de socket al servidor
 * Si se acepta el socket, se muestra su direccion IP
 * Luego creamos el PrintWriter para hablarale al cliente y le saludamos
 * Al final, creamos los catch de los dos try, el pequeño por si no se conecta el cliente y
 * el segundo por si no arranca correctamente el servidor
 * ----------------------------------------------------------------------------------------------------
 * SI INTENTAMOS CONECTAR VARIOS CLIENTES A LA VEZ(nc localhost 7777) -> NOS DIRÁ QUE EL PUERTO YA ESTÁ EN USO
 * **/


class ServidorTCPEj1 {
    public static void main(String[] args){
        int puerto = 7777;

        try (ServerSocket ss = new ServerSocket(puerto)){
            System.out.println("Servidor escuchando en el puerto " + puerto);

            while (true){
                try (Socket s = ss.accept()){
                    Scanner sc = new Scanner(s.getInputStream());
                    PrintWriter salida = new PrintWriter(s.getOutputStream(),true);
                    String msg = sc.nextLine();
                    System.out.println(msg);
                    salida.println(msg);
                    System.out.println("Se ha conectado un cliente al servidor");

                }catch (IOException e){
                    System.out.println("Error con el cliente: " + e.getMessage());
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
