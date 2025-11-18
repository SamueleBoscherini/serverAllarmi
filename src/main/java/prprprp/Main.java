package prprprp;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {

    public static void main(String[] args) throws IOException {
        
        try(ServerSocket ss = new ServerSocket(3000);) {
            do {
                Socket sc = ss.accept();
                ClientThread t = new ClientThread(sc);
                t.start();
            } while (true);
        }
    }

}