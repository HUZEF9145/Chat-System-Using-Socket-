import java.io.*;
import java.net.*;


public class Server {



    public static void main(String[] args) {
        try {
                ServerSocket serverSocket = new ServerSocket(5000);
                System.out.println("Server is started on port 5000...");
                System.out.println("Waiting for client...");

                Socket socket = serverSocket.accept();
                System.out.println("Client Connected...");

            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            while(true){
                 String ClientMessage = reader.readLine();
               System.out.println("CLient: "+ ClientMessage);
               System.out.print("You: ");
               String reply = keyboard.readLine();
               writer.println(reply);

                if (ClientMessage == null) {
                    System.out.println("Client disconnected.");
                    break;
                }

                if(ClientMessage.equalsIgnoreCase("bye")){
                    break;
                }

              

            }

            keyboard.close();
            reader.close();
            writer.close();
            socket.close();
            serverSocket.close();






        } catch (Exception e) {
        e.printStackTrace();
    }
        
        
    }
}