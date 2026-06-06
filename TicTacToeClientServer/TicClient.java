import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
/**
 * This class sets up the client for the tic tac toe connection
 * @author Josh Banaszak
 *
 */
public class TicClient {
	String userInput = "";
	ArrayList<String> messageList = new ArrayList<>();
    PrintWriter out = null;
    BufferedReader in = null;
    public static void main(String args[]) {
        String host = "127.0.0.1";
        int port = 8081;
        new TicClient(host, port); 
    }

    public TicClient(String host, int port) {
        try {
            String serverHostname = new String("127.0.0.1");
            System.out.println("Connecting to host " + serverHostname + " on port " + port + ".");
            System.out.println("Welcome to Tic Tac Toe!\nAfter entering a commmand, hit enter twice.");
            System.out.println("For best results, hit enter once before entering a choose command.");
            Socket echoSocket = null;
            Thread messageIn = new Thread() {
            	public void run() {
            		while(true) {
            			try {
            				String s = in.readLine();
            				messageList.add(s);	
            			}
            			catch(IOException e) {}
            		}
            	}
           };
           
            try {
                echoSocket = new Socket(serverHostname, 8081);
                out = new PrintWriter(echoSocket.getOutputStream(), true);
                in = new BufferedReader(new InputStreamReader(echoSocket.getInputStream()));    
            } catch (UnknownHostException e) {
                System.err.println("Unknown host: " + serverHostname);
                System.exit(1);
            } catch (IOException e) {
                System.err.println("Unable to communicate with server");
                System.exit(1);
            }

            BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));   
           	messageIn.start(); 	
            while (true) { 
            	for(int i = 0; i < messageList.size(); i++) {
                	if(messageList.get(i) == null) {
                		out.close();
                		in.close();
                		stdIn.close();
                		echoSocket.close();
                		break;
                	}
            		if(messageList.get(i) != "" || messageList.get(i) != "\n" || messageList.get(i) != " " || messageList.get(i) != "\r" || messageList.get(i) != null) {
            			System.out.println("server: " + messageList.get(i));
            		}
               }
                	userInput = stdIn.readLine();
                	
                //does nothing but catch an empty string.
                if("".equals(userInput)){
               	
                }
                else {
                	out.println(userInput);
                }
                for(int i = 0; i < messageList.size(); i++) {
                	if(messageList.get(i) == null) {
                		out.close();
                		in.close();
                		stdIn.close();
                		echoSocket.close();
                		break;
                	}
                	if(messageList.get(i) != "" || messageList.get(i) != "\n" || messageList.get(i) != " " || messageList.get(i) != "\r"|| messageList.get(i) != null) {         
                		System.out.println("server: " + messageList.get(i));
                	}
                	

                }
                messageList.clear();
    	
                }
            /*
             * closing resources
             */

        } catch (Exception e) {
            System.out.println("Server has closed");
        }
    }
}
