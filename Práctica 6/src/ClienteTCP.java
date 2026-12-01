import java.util.*;
import java.net.*;
import java.io.*;

public class ClienteTCP {
    public static void main(String[] args) throws IOException {
        int port = 7777;

        try (ServerSocket s = new ServerSocket(port)) {
            Scanner sc = new Scanner(s.accept().getInputStream());
            PrintWriter salida = new PrintWriter(System.out); //System.out para escribir lo que yo quiera

            while(sc.hasNextLine()) {
                salida.println(sc.nextLine());
            }
        }

    }
}
