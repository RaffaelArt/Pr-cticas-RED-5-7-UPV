package Ej5;

import java.net.*;
import java.io.*;
import java.util.*;

public class ServidorUDP {
    public static void main(String[] args) throws IOException {
        DatagramSocket s = new DatagramSocket(7777);
        DatagramPacket p = new DatagramPacket(new byte[1024], 1024);
        System.out.println("Servidor listo.");

        s.receive(p);
        System.out.println(new String(p.getData(),0,p.getLength()));

        DatagramPacket res = new DatagramPacket(new byte[1024], 1024, p.getAddress(),p.getPort());
        Date now = new Date();
        String now_string = now.toString() + "\r\n";
        res.setData(now_string.getBytes());
        res.setLength(now_string.getBytes().length);
        s.send(res);
    }
}
