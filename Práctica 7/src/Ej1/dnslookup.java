package Ej1;

import java.net.*;
import java.io.*;
import java.util.Scanner;


public class dnslookup {
    public static void main(String[] args) throws IOException {

        if (args.length == 0) { //si el numero de argumentos es 0, es que no le he pasado nada
            System.err.println("Uso: java dnslookup <hostname>");
            return;
        }
        try {
            InetAddress dir = InetAddress.getByName(args[0]);   //buscamos la IP del servidor que hemos puesto y la guardamos en un InetAdress llamado dir
            System.out.println(dir.toString()); //lo mostramos

        }catch (UnknownHostException e){System.out.println("No se ha podido traducir el nombre del host");}
    }
}
