import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) throws Exception {
        
        try {
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Server started");

            Socket socket = ss.accept();
            System.out.println("Client connected");

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(),true);

            String message = reader.readLine();
            System.out.println("Client says " + message);

            writer.println("Hello client message recieved");

            socket.close();
            System.out.println("Connection closed");


        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

