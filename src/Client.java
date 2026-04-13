import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String serverIP = "localhost";

        int serverPort = 8087;

        try (Socket socket = new Socket(serverIP, serverPort)) {
            System.out.println("Successful connection");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String greeting = in.readLine();
            System.out.println("Server: " + greeting);

            String name = "Karina";
            out.println(name);

            String response = in.readLine();
            System.out.println("Server: " + response);
        } catch (IOException e) {
            System.err.println("Connection error: " + e.getMessage());
        }
    }
}
