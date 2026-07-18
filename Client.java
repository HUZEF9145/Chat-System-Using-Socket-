import java.io.*;
import java.net.*;


public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);

            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

         while (true){

            System.out.print("You: ");
            String msg = keyboard.readLine();
            writer.println(msg);
            String ServerMessage = reader.readLine();
            System.out.println("Server: "+ ServerMessage);
            if (msg == null) {
                    System.out.println("Client disconnected.");
                    break;
                }

            if(msg.equalsIgnoreCase("bye")){
                break;
            }


            



           


            }

            keyboard.close();
            reader.close();
            writer.close();
            socket.close();
        } catch (Exception e) {
             e.printStackTrace();
            
        }
        
    }
}