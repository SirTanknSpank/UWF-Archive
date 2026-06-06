
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;


/**
 * This class sets up the server for the TicTacToe client/server connection
 * @author Josh Banaszak
 *
 */
public class TicServer extends Thread {
    public static final int PORT_NUMBER = 8081;
    private static int playerNum = 0;
    private static int helloCount = 0;
    protected Socket socket;
    static TicGame theGame = new TicGame();
    static int socketPortNum;
    static int firstSocketNum;
    static int secondSocketNum;
    static String playerOne;
    static String playerTwo;
    DataOutputStream dos = null;
    DataInputStream dis = null;
    static boolean gameStarted = false;
    static ArrayList<TicServer> clientList = new ArrayList<>();
    
    private TicServer(Socket socket) {
        this.socket = socket;
        int displayPlayer = playerNum + 1;
        System.out.println("Player " + displayPlayer + " is attempting to connect...");
        socketPortNum = socket.getPort();
        start();
    }

    public void run() {  
        try {
        	dis = new DataInputStream(socket.getInputStream());
            dos = new DataOutputStream(socket.getOutputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(dis));
            String request;  

            while ((request = br.readLine()) != null) {
                System.out.println("Message received:" + request);       
                /*
                 * Hello command, saves the name on the server
                 * Also sets the start of the game to true
                 */
                if(request.matches("(?:hello) ?.*")) {
                	String playerName = request.trim();
                	String twoCheck = ", we need one more to start!";
                	
                	playerName = playerName.substring(5);
                	playerName = playerName.trim();
                	
                	helloCount++;
                	if(helloCount == 1 ) {
                		theGame.setPlayerOneName(playerName);
                	}
                	if(helloCount == 2) {
                		theGame.setPlayerTwoName(playerName);
                		twoCheck = (", starting the game!");
                		gameStarted = true;
                	}
                	dos.writeBytes(playerName + " has joined the game. " + playerName + " is player " + helloCount  + " "+ twoCheck + "\n");
                	
                }
                /**
                 * Quit command, kills the server
                 */
                if(request.matches("(?:quit)")) {
                	dos.writeBytes("A player has quit\n");
                	break;
                }
                /**
                 * Choose command
                 * Choose NEEDS to be in the format of choose<int><int><int>
                 * First int is player number(0-1), second is the row number (0 - 2), third is column number (0-2)
                 * No spaces are allowed, it WILL break this
                 */
                if(request.matches("(?:choose)\\d\\d\\d") && gameStarted) {
                	/*
                	 * Says if there is only one player to the client         
                	 */
                	if(playerNum == 1) {
                		dos.writeBytes("We don't have two players yet!\n");
                	}
                	else {
                		request = request.substring(6);
                		int playerInt = Integer.valueOf(request.charAt(0) - '0');
                		int rowInt = Integer.valueOf(request.charAt(1) - '0');
                		int columnInt= Integer.valueOf(request.charAt(2) - '0');
                		/*
                		 * Bad input data check
                		 */
                		if(rowInt < 0 || rowInt > 2 || columnInt < 0 || columnInt > 2) {
                			dos.writeBytes("Bad input data, try again\n");
                		}			
                		/**
                		 * Checking for a valid move. If so, makes the move
                		 */
                		else if(theGame.checkBoard(rowInt, columnInt) == false) {
                			boolean chooseCheck = theGame.choose(playerInt, rowInt, columnInt);
                			/**
                			 * Checking to see if that move made the win.
                			 */
                			if(chooseCheck == true && theGame.winCheck() == true) {             				
                				if(playerInt == 1) { //if player 1 won
                					for(int i = 0; i < clientList.size(); i++) {
                						clientList.get(i).dos.writeBytes(theGame.getPlayerOneName() + " has won the game!\n");                				
                					}	
                				}
                				if(playerInt == 2) { //if player 2 won
                					for(int i = 0; i < clientList.size(); i++) {
                						clientList.get(i).dos.writeBytes(theGame.getPlayerTwoName() + " has won the game!\n");
                					}
                				}
                			}
                			else if(chooseCheck == true){
                        		for(int i = 0; i < clientList.size(); i++) {
                        			clientList.get(i).dos.writeBytes("Player " + playerInt+ " has chosen " + rowInt + " " + columnInt + "\n");  
                        		}	          				
                			}
                			else {
                				dos.writeBytes("It's not player " + playerInt +"'s turn\n");
                			}          			           		
                		}
                		/**
                		 * If the space is taken
                		 */
                		else {
                			dos.writeBytes("Position " + rowInt + ", " + columnInt + " is taken. Try again!\n");
                		}  
                		//printing the board to each client
                		for(int i = 0; i < clientList.size(); i++) {
                			clientList.get(i).dos.writeChars(theGame.printBoard());
                		}
                		 
                		if(theGame.winCheck() == true) { //closing everything upon a win
                			clientList.get(0).socket.close();
                			clientList.get(1).socket.close();
                			break;
                		}    		
                	}
                }
                else {
                	continue;
                }
            }       
        } catch (IOException ex) {
            System.out.println("Unable to get streams from client");
            playerNum--;
        } finally {
            try {
            	dis.close();
            	dos.close();
                socket.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Starting TicTacToe server...");
        ServerSocket server = null;
        try {
            server = new ServerSocket(PORT_NUMBER);
         
            while (true) {
            	clientList.add(new TicServer(server.accept()));
              	playerNum++;
              		
              		//first player has connected
                    if(playerNum == 1) {
                    	theGame.setXnum(playerNum);
                    	firstSocketNum = socketPortNum;
                    	System.out.println("Player " + playerNum + " has connected!");
                    	playerOne = "You are player one!";
                    	
                    }
                    //second player connected
                    if(playerNum == 2) {
                    	secondSocketNum = socketPortNum;
                    	theGame.setOnum(playerNum);             
                    	System.out.println("Player " + playerNum + " has connected!");
                    	playerTwo = "You are player Two!";
                    	theGame.setLetters(firstSocketNum, secondSocketNum);
                    }
                    //3rd+ player connected, says no to that player.
                    if(playerNum >= 3) {
                    	System.out.println("We already have two players for this game.");
                    	playerNum--;
                    	clientList.remove(clientList.size()-1);
                    }
                    if(theGame.winCheck() == true) {
                    	server.close();
                    }
            }
                
        } catch (IOException ex) {
            System.out.println("Unable to start server.");
        } finally {
            try {
                if (server != null)
                    server.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}