
import org.json.JSONObject;

import java.io.IOException;
import java.net.*;
import java.io.*;



/**
 * Reading represents a client-side task that continuously reads messages
 * from a server socket and enqueues them into an UnreadMessagesQueue.
 *
 * <p>This class implements {@link Runnable}, allowing it to be executed
 * on a separate thread to ensure non-blocking message processing.</p>
 */

public class Reading implements Runnable{

    /** The client socket that's connected to the server. */

    private final Socket socket;

    /** Queue where incoming messages are stored. */
    private final UnreadMessagesQueue queue;

    public void run() {

        /* This method identifies the json message if it was valid or invalid and
         * handles each message differently. */

        try {

            //reading from server
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String line;

            // Read lines continuously until the server closes the connection
            while ((line = reader.readLine()) != null) {
                JSONObject msg = new JSONObject(line);
                if (msg.has("Error")) {// Print errors if received
                    System.out.println(msg.getString("Error"));
                } else {// Enqueue valid messages into the unread messages queue
                    queue.enqueue(msg);
                }
            }



            }
        catch(IOException e){//if reading from the server
            System.out.println("Unable to read from the server");
        }
    }

    //constructor to initialize instance variable
    Reading(Socket socket,UnreadMessagesQueue queue){
        this.socket=socket;
        this.queue= queue;
    }
}
