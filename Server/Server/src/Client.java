import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws Exception {

        try {
            Socket socket = new Socket("192.168.137.109",5000);
            System.out.println(" connected");

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);

            String message;
            while (true) {
                System.out.println("Enter a message ");
                message = br.readLine();

                if("exit".equalsIgnoreCase(message)){
                    break;
                }

                out.println(message);
                System.out.println("Server replied " + in.readLine());

            }

            socket.close();
            System.out.println("Connection closed");

        } catch (IOException e){
            e.printStackTrace();
        }

    }
}
