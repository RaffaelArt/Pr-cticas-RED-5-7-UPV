package Ej4;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Scanner;

public class ServidorUDP {
    public static void main(String[] args) throws IOException {
        try(DatagramSocket s = new DatagramSocket(7777)) {
            DatagramPacket p = new DatagramPacket(new byte[1024], 1024);
            Scanner sc = new Scanner(System.in);

                System.out.println("Esperando cliente...");

            while(true) {
                s.receive(p);
                byte[] buf;
                System.out.println(new String(p.getData(),0,p.getLength()));

                while (true){
                    buf = sc.nextLine().getBytes();
                    DatagramPacket dp = new DatagramPacket(buf, buf.length,p.getAddress(),p.getPort());
                    s.send(dp);
                }
            }
        }
    }
}
