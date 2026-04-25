import java.net.*;
import java.io.*;

public class client {
    public static void main(String[] args) {
        try{
            Socket socket = new Socket("localhost" , 1234);
            System.out.println("Client connected");

            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();

            ChatUI ui = new ChatUI(message -> {
                try {
                    out.write(message.getBytes());
                    out.flush();
                } catch (Exception e) {
                    System.out.println("Send failed");
                }
            });

            //Thread for receiving messages
            Thread receiveThread = new Thread(() -> {
                try{
                byte[] buffer = new byte[1024];
                
                while(true){
                    int bytes = in.read(buffer);
                    
                    if (bytes == -1) break;
                    
                    String message = new String(buffer , 0, bytes);
                    ui.displayMessage(message);
                }
                }catch(Exception e){
                    System.out.println("client disconnected");
                }
            });  

            receiveThread.start();
        }catch(Exception e){
            //e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}