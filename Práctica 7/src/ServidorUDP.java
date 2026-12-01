import java.net.*;
import java.io.*;

/**El servidor recibe un datagrama, lo trata y lo vuelve a enviar**/


public class ServidorUDP {
    public static void main(String[] args) throws IOException {
        DatagramSocket s = new DatagramSocket(7777); /**Crea el socket**/
        DatagramPacket p = new  DatagramPacket(new byte[512], 512);/**Sirve para recibir y enviar los datagramas (mensajes en bytes)**/

        while(true){
            s.receive(p); /**Se pone en espera hasta que recibe algo**/
            //codigo
            s.send(p); /**Se envia el datagrama con lo que se haya hecho en el codigo**/
        }
    }
}
