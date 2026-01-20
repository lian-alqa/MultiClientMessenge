

import java.io.IOException;
import java.net.*;

/**
 * Server represents an always-on server that listens for incoming client connections
 * and creates a dedicated thread for each client session.
 *
 * <p>This server uses Java's {@link Runnable} interface and {@link Thread} class
 * to handle multiple clients concurrently, ensuring low-latency communication.</p>
 */


public class Server {


    public static void main(String [] args) throws IOException {



        try{
            int port = 1000;
            ServerSocket server = new ServerSocket(port);
            // server socket created to enable listening to client on port 1000


            while(true){ // Continuously accept client connections


                Socket socket= server.accept();// Wait for a client


                // Start a new thread for each client session
                new Thread(new ClientSession(socket)).start();


            }



        }
        catch(Exception e){
            System.out.println("Something wrong happened with the server, please try again");
        }



    }


}