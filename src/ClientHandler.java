

import java.io.*;
import java.net.*;

public class ClientHandler implements Runnable {

    /*
    THis class will handle multiple clients simultaneously
    it'll be the thread
     */

    private Socket socket;
    private BufferedReader reader;
    private BufferedWriter writer;


    ClientHandler(Socket socket){
        this.socket=socket;
        setReader(socket);
        setWriter(socket);

    }



    private void setReader(Socket socket){


        try {
             this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }

    }
    private void setWriter(Socket socket){


        try {
            this.writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void run(){




    }

    //this class will handle reading and writing to clients


    public void readFromClient(){

        //This method will read from the client


    }



}
