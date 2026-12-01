package Ej5;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClientUDP {
    public static void main(String[] args) throws IOException {
        DatagramSocket s = new DatagramSocket();
        InetAddress dir = InetAddress.getByName("localhost");

        String msg = "Soy cliente y me he conectado, necesito la fecha y hora actual";
        byte[] buf = msg.getBytes();
        DatagramPacket p = new DatagramPacket(buf, buf.length, dir, 7777);
        //s.send(p);

            DatagramPacket dp = new DatagramPacket(new byte[1024], 1024);
            s.receive(dp);
            System.out.println("Respuesta del servidor: " + new String(dp.getData(),0,dp.getLength()));


    }
}
