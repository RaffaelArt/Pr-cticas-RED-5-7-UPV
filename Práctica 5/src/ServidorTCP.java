import java.net.*;
import java.io.*;
import java.util.*;

/**Primero intentas crear el ServerSocket
 * Si se crea, mientras no se pare, intentamos aceptar una peticion de socket al servidor
 * Si se acepta el socket, se muestra su direccion IP
 * Luego creamos el PrintWriter para hablarale al cliente y le saludamos
 * Al final, creamos los catch de los dos try, el pequeño por si no se conecta el cliente y
 * el segundo por si no arranca correctamente el servidor
 * **/


class ServidorTCP {
    public static void main(String[] args){
        int puerto = 7777;

        try (ServerSocket ss = new ServerSocket(puerto)){
            System.out.println("Servidor escuchando en el puerto " + puerto);

            while (true){
                try (Socket s = ss.accept()){
                    System.out.println("Cliente conectado: " + s.getRemoteSocketAddress());
                    Scanner sc = new Scanner(s.getInputStream());
                    PrintWriter salida = new PrintWriter(s.getOutputStream(),true);
                        salida.println("Hola cliente, bienvenido al servidor");
                    System.out.println(sc.nextLine());
                }catch (IOException e){
                    System.out.println("Error con el cliente: " + e.getMessage());
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
