import java.io.IOException;
import java.io.*;
import java.net.*;
import java.util.Scanner;
import org.json.JSONObject;


/**
 * Client represents a simple chat client that connects to a server,
 * sends messages to other clients, and reads unread messages asynchronously.
 *
 * <p>This class uses a {@link Socket} to communicate with the server, a
 * {@link UnreadMessagesQueue} to store unread messages, and a separate
 * {@link Thread} running {@link Reading} to continuously receive messages.</p>
 *
 * <p>Users can choose to:
 * <ul>
 *     <li>Write a message to a specific client</li>
 *     <li>Read all unread messages from the queue</li>
 * </ul></p>
 */
public class Client  {


    /** Scanner to read user input from the console. */

    static Scanner input = new Scanner(System.in);

    /** Queue to store unread messages received from the server. */
    static UnreadMessagesQueue queue = new UnreadMessagesQueue();

    public static void main(String [] args){





            try{
                // Connect to server
                String address = InetAddress.getLocalHost().getHostName();
                int port =1000;
                Socket socket = new Socket(address,port);

                // Prepare JSON message and writer

                JSONObject message=new JSONObject();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

                // Send client name to the server to store the name with the socket
                System.out.print("Please enter your name ...");
                String name = input.nextLine() ;
                message.put("Name",name);
                writer.write(message+"\n");
                writer.flush();
                message.clear();



                // Start a separate thread to continuously read messages from the server
                String service ;
                new Thread(new Reading(socket,queue)).start();

                // Main loop for user interaction

                while(true){



                    System.out.println("What would you like to do");
                    System.out.println("1- Write to clients");
                    System.out.println("2- Read unread messages");

                    System.out.print(".....");
                    service = input.nextLine().toUpperCase();


                    // Handle writing messages

                    if(service.contains("WRITE")|| service.equalsIgnoreCase("1")) {

                            // we can write to a server
                            System.out.print("Enter a message you want to send.. ");
                            String text = input.nextLine();

                            System.out.print("To whom would you like to send it? ");
                             String receiver = input.nextLine();

                            message.put("Message", text);
                            message.put("Receiver", receiver);

                            writer.write(message+ "\n");
                            writer.flush();
                            message.clear();

                        // small delay to ensure message is sent
                            try {
                            Thread.sleep(100);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                    }




                    // Handle reading unread messages

                    else if (service.contains("READ")|| service.equalsIgnoreCase("2")) {

                        int counter=1;
                        Node temp;
                        if(queue.isEmpty()){
                            System.out.println("No new messages.. ");
                            System.out.println("----------------------------");
                            continue;
                        }
                        // Dequeue and print all unread messages
                        while((temp=queue.dequeue())!=null){

                                System.out.println("------------Message " + (counter++) + "----------------------");
                                System.out.println();
                                System.out.println(temp.getMessage().get("Sender") + ": ");
                                System.out.println((String) temp.getMessage().get("Message"));
                                System.out.println();
                                System.out.println("--------------------------------------------------------");


                        }

                    }
                    else{ // Invalid input by user
                        System.out.println("----------------------------");
                        System.out.println("your input is invalid. Please choose from the available options");
                        System.out.println("----------------------------");

                    }


                    System.out.println("----------------------------");



                }



                }

            catch(IOException e){
                System.out.println("Something wrong happened with the client connection, please try again");
            }


        }


}
