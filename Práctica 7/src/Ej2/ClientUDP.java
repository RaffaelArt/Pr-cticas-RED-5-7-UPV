package Ej2;

import java.net.*;
import java.io.*;


public class ClientUDP {
    public static void main(String[] args) throws IOException {
        DatagramSocket s = new DatagramSocket();
        System.out.print("IP asignada por el S.O: " + s.getLocalAddress() + "\r\n"); //devuelve la ip local. Es 0.0.0.0 porque no hemos indicado cual, entonces elige todos los que se pueda
        System.out.print("Puerto asignado por el S.O: " + s.getLocalPort() + "\r\n");    //devuelve el puerto solo

        s.close();
    }
}
