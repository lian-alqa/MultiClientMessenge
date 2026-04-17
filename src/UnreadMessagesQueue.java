import org.json.JSONObject;

/**
 * UnreadMessagesQueue represents a simple queue data structure
 * for storing unread messages in the order they arrive.
 * It uses a linked-list implementation via Node.
 */


public class UnreadMessagesQueue {


    Node firstNode;  //pointer to the first node
    Node lastNode; // pointer tot he last node


    //constructor initializing the pointers to null, given that the queue is empty
    UnreadMessagesQueue(){
            firstNode=null;
            lastNode=null;

    }

    public synchronized Node dequeue(){

        /**This method removes the node in order (FIFO) using
          the pointer firstNode and returns the first Node until
         the queue is empty */


        if(isEmpty()){
            return null;
        }
        else if(firstNode==lastNode){

            Node temp = firstNode;
            lastNode=firstNode=null;
            return temp;
        }
        else {

            Node temp=firstNode;
            firstNode=firstNode.getNextNode();
            return temp;
        }


    }

    public synchronized void enqueue(JSONObject message) {


        //adds messages to the queue of messages that are waiting to be read

        Node newNode = new Node(message);

        if (isEmpty()) {
            firstNode = lastNode = newNode;
        } else {
            lastNode.setNextNode(newNode);
            lastNode = newNode;
        }
    }



    public synchronized boolean isEmpty(){
        // checks if there are messages that we can dequeue or not
        return firstNode==null;
    }



    //getters and setters methods


    public Node getFirstNode() {
        return firstNode;
    }

    public Node getLastNode() {
        return lastNode;
    }

    public void setFirstNode(Node firstNode) {
        this.firstNode = firstNode;
    }

    public void setLastNode(Node lastNode) {
        this.lastNode = lastNode;
    }
}
