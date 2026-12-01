package Ej3;

import java.net.*;
import java.io.*;

public class ClientUDP {
    public static void main(String[] args) throws IOException {

        try(DatagramSocket s = new DatagramSocket()) {
            InetAddress dir = InetAddress.getByName("localhost");
            String msg = "Rafael Artavazdyan Abelyan\r\n";
            byte[] buf = msg.getBytes();

            DatagramPacket p = new DatagramPacket(buf, buf.length, dir, 7777);
            s.send(p);
        }

    }
}
