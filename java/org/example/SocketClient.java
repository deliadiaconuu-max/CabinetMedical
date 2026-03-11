package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class SocketClient {

    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    //    Deschide conexiunea către serverul care rulează pe IP-ul și portul dat
//    Inițializează PrintWriter și BufferedReader pentru trimiterea/primirea mesajelor

    public void startConnection(String ip, int port) throws IOException {
        clientSocket = new Socket(ip, port);
        out = new PrintWriter(clientSocket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
    }


    public String sendMessage(String msg) throws IOException {
        out.println(msg);
        String resp = in.readLine();
        return resp;
    }


    //    Închide toate resursele deschise: fluxuri de date și socketul în sine.
    //  Se apelează la finalul sesiunii sau la ieșirea din aplicație.

    public void stopConnection() throws IOException {
        in.close();
        out.close();
        clientSocket.close();
    }
}
