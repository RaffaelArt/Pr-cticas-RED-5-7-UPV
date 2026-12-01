package Ej6;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketTimeoutException;
import java.util.Date;

public class ServidorUDP {
    public static void main(String[] args) throws IOException {
        DatagramSocket s = new DatagramSocket(7777);
        System.out.println("Servidor iniciado correctamente. Esperando el mensaje del cliente... \r\n");
        DatagramPacket p = new DatagramPacket(new byte[1024], 1024);

        try {
            s.setSoTimeout(5000);
            s.receive(p);
            System.out.println("Recibendo al cliente...");
            System.out.println("Mensaje del cliente: " + new String(p.getData(),0,p.getLength()));

            DatagramPacket res = new DatagramPacket(new byte[1024], 1024, p.getAddress(),p.getPort());
            Date now = new Date();
            String now_string = now.toString() + "\r\n";
            res.setData(now_string.getBytes());
            res.setLength(now_string.getBytes().length);
            System.out.println("Enviando petición...");
            s.send(res);
            s.close();
        }catch (SocketTimeoutException e){
            String error = "Tiempo de respuesta excedido. El cliente no ha enviado nada. \n Apagando servidor...\r\n";
            System.out.println(error);
            s.close();
        }
    }
}
