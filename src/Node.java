import org.json.JSONObject;



/** This class stores every unread message and a pointer the next unread message
 * if there was one that has been received in an individual node that will either be
 * queued or dequeued through the UnreadMessagesQueue */



public class Node {

    private JSONObject message ; // the message itself that'll be stored in JSON format
    private Node nextNode; // the node that stores the next unread message if there was one

    /** we have two constructors, one will only store the currently received message, and it won't be pointing to
     * successor message. While the other constructor will store both the current message and the
     * successor message */


    Node(JSONObject message){
        this(message,null);

    }
    Node(JSONObject message, Node nextNode){
        this.message=message;
        this.nextNode=nextNode;
    }



    //getters and setters methods

    public Node getNextNode(){
        return nextNode;
    }

    public void setNextNode(Node nextNode){
        this.nextNode=nextNode;
    }

    public JSONObject getMessage() {
        return message;
    }
}
