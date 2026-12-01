package Ej4;

import java.net.*;
import java.io.*;

public class ClientUDP {
    public static void main(String[] args) throws IOException {
        DatagramSocket s = new DatagramSocket();
        InetAddress dir = InetAddress.getByName("localhost");

        String msg = "Soy cliente y me he conectado";
        byte[] buf = msg.getBytes();
        DatagramPacket p = new DatagramPacket(buf, buf.length, dir, 7777);
        s.send(p);

        while(true){
            DatagramPacket dp = new DatagramPacket(new byte[1024], 1024);
            s.receive(dp);
            System.out.println("Mensaje del servidor: " + new String(dp.getData(),0,dp.getLength()));
        }

    }
}
