import java.io.*;
import java.net.*;


public class ClientUDP {
    public static void main(String[] args) throws IOException {
        DatagramSocket s = new DatagramSocket();    //crea el socket
        InetAddress dir = InetAddress.getByName("zoltar.redes.upv.es");     //donde nos queremos conectar pa enviar el datagrama
        String msg = "Hola, esto es un mensaje\r\n";    //crea el mensaje
        byte[] buf = new byte[256]; //creamos el array donde almacenamos nuestro mensaje
        buf = msg.getBytes();   //convertimos msg a bytes para enviarlo

        DatagramPacket p = new DatagramPacket(buf, buf.length,dir,7777);    //creamos el datagrama con el menasje, el tamaño, el serivor y el puerto
        s.send(p);  //lo enviamos
        s.receive(p);   //recogemos la respuesta del servidor

        String ans = new String(p.getData(),0,p.getLength());   //convertimos la respuesta del servidor en String para poder leerlo
        System.out.println(ans);    //lo imprimimos
        s.close();  //cerramos el socket
    }
}
