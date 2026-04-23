// ClientHandler class to handle each client in a separate thread

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

class ClientHandler implements Runnable {
   private final Socket clientSocket;
   /**
 * @param socket
 */
public ClientHandler(Socket socket) {
       this.clientSocket = socket;
   }
   @Override
   public void run() {
       try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
           String message;
           while ((message = in.readLine()) != null) {
               System.out.println("Received from client: " + message);
               out.println("Echo: " + message); // Echo message back to the client
           }
       } catch (IOException e) {
           e.printStackTrace();
       } finally {
           try {
               clientSocket.close();
           } catch (IOException e) {
               e.printStackTrace();
           }
       }
   }
}