package Ej3;

import java.io.*;
import java.net.*;

public class ServidorUDP {
    public static void main(String[] args) throws IOException {
        try(DatagramSocket s = new DatagramSocket(7777)) {
            DatagramPacket p = new DatagramPacket(new byte[1024], 1024);

            while(true) {
                s.receive(p);
                byte[] buf = p.getData();
                System.out.println(new String(p.getData(),0,p.getLength()));
            }
        }
    }
}
