
import org.json.JSONObject;
import java.io.*;
import java.net.*;
import java.util.HashMap;

/**
 * ClientSession represents a single client connected to the server.
 *
 * <p>This class implements {@link Runnable} to handle communication
 * with one client on a dedicated thread. It reads messages from the client,
 * verifies the client's identity, and forwards messages to other connected clients.</p>
 *
 * <p>Features:
 * <ul>
 *   <li>Keeps track of connected clients using a static HashMap</li>
 *   <li>Verifies new clients by reading their "Name" on first connection</li>
 *   <li>Forwards messages to the intended receiver if online</li>
 *   <li>Sends error messages if the receiver is offline or does not exist</li>
 * </ul>
 * </p>
 */
public class ClientSession implements Runnable{
    /** Static map of client names to their sockets for all connected clients. */

    private static HashMap<String,Socket> clients = new HashMap<>();

    /** The socket associated with this client session. */

    private Socket socket;

    /** Reader for incoming messages from this client. */

    private BufferedReader reader;

    /** Writer for sending messages to another client. */

    private BufferedWriter writer;

    /** Flag to indicate whether the client has been verified (sent their name). */

    private boolean isVerified = false;

    /** The intended receiver of the current message. */

    private String receiver;

    /** The verified name of this client. */

    private String name;


    /**
     * Entry point for the client session thread.
     *
     * <p>This method continuously reads messages from the client and forwards them
     * to the intended receiver. If the client disconnects, it removes the client from
     * the static clients map.</p>
     */
    @Override
    public void run(){
        setBufferReader();


      String message;
      try {            // Continuously read messages from this client

          while ((message = reader.readLine()) != null) {
              readFromClient(message);// Parse and verify
              sendToClient(message);// Forward if appropriate
          }

      }catch(IOException e){  // Remove client from active clients map when disconnected

          System.out.println(name+" has been disconnected");

      }
      finally {
                clients.remove(name);
      }

    }

    /**
     * Constructs a ClientSession for a given socket.
     *
     * @param socket the client socket to handle
     */
    ClientSession(Socket socket){
        this.socket = socket;
    }



/**
 * Sends a message to the intended receiver if they are online.
 *
 * <p>If the receiver does not exist or is offline, an error message
 * is sent back to the sender.</p>
 *
 * @param message the raw JSON string received from the sender
 */

    private void sendToClient(String message) {
        try {

            Socket recevierSocket = clients.get(receiver);
            if(null==recevierSocket)
            {
                if(!isVerified){ // Only skip verification message

                    isVerified=true;
                    return;
                }


                // Send error message back to sender
                BufferedWriter temp = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                JSONObject error = new JSONObject();
                error.put("Sender", "SERVER");
                error.put("Error", receiver + " doesn't exist or is offline");

                temp.write(error.toString());
                temp.newLine();
                temp.flush();
                return;
            }

            setBufferWriter(recevierSocket);
            JSONObject sentMessage = new JSONObject();
            JSONObject jo= new JSONObject(message);
            sentMessage.put("Sender", name);
            sentMessage.put("Message",jo.getString("Message"));
            writer.write(sentMessage.toString());
            writer.newLine();
            writer.flush();
        }catch(IOException e){
            System.out.println("Unable to write to "+receiver);
        }
    }


    /**
     * Reads and parses a message from the client.
     *
     * <p>If the client is not verified yet, the first message is expected
     * to contain the "Name" field. After verification, this method updates
     * the intended receiver of messages.</p>
     *
     * @param message the raw JSON string from the client
     */

    private void readFromClient(String message) {
        //we'll read from the client

            if(!isVerified){
                JSONObject jo = new JSONObject(message);
                name =jo.getString("Name");
                System.out.println(name+ " has been connected");
                clients.put(name,socket);
            }

        else {
                 JSONObject jo = new JSONObject(message);
                receiver= jo.getString("Receiver");

            }
        }


    //getter and setters

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    /**
     * Sets up the BufferedReader for this client's socket.
     */
    private void setBufferReader(){

        try {
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        }catch(IOException e){
            System.out.println("Failed to setup the bufferReader");
        }
    }

    /**
     * Sets up the BufferedWriter for the given receiver socket.
     *
     * @param socketReceiver the socket to write messages to
     */

    private void setBufferWriter(Socket socketReceiver){
        try {
            writer = new BufferedWriter(new OutputStreamWriter(socketReceiver.getOutputStream()));

        }catch(IOException e){
            System.out.println("Failed to setup the BufferWriter");
        }
    }



}
