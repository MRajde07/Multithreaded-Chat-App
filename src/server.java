
import java.util.*;
import java.net.*;
import java.io.*;
public class server {
    static ArrayList <Socket> clients = new ArrayList<>();
    static int clientCount = 0;

    static class clientHandler extends Thread{
        Socket socket;
        String name;

        clientHandler(Socket socket , String name){
            this.socket = socket;
            this.name = name;
        }

        public void run(){
            try{
            InputStream in = socket.getInputStream();
            byte[] data = new byte[1024];

            while(true){
                int bytes = in.read(data);
                if(bytes == -1) break;

                String message = new String(data , 0 , bytes);
                System.out.println(name + ": " + message);

                broadcast(name + ": " + message);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println(name + " left the chat");
        broadcast(name + " left the chat");

        clients.remove(socket);
        }
    } 

    public static void broadcast(String message){
        try {
            for(Socket s : clients){
                OutputStream out = s.getOutputStream();
                out.write(message.getBytes());
                out.flush();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(1234);
            System.out.println("Server started. Waiting for clients...");

            while(true){
                Socket socket = server.accept();
                clientCount++;
                String clientName = "Client " + clientCount;
                
                System.out.println(clientName + " connected");
                clients.add(socket);

                broadcast(clientName + " joined the chat");
                new clientHandler(socket , clientName).start();
            }
        } catch (Exception e) {
            System.out.println("ERROR:" + e.getMessage());
        }
    }
}