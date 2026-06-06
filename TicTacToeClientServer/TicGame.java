/**
 * This class contains the logic for the Tic Tac Toe game
 * @author Josh Banaszak
 *
 */
public class TicGame {
	private String[][] theBoard = new String[3][3];
	private int playerXNum;
	private int playerONum;
	private int turnNum;
	private String playerOneName;
	private String playerTwoName;
	
	public TicGame() {
		playerXNum = -1;
		playerONum = -2;
		turnNum = -1;
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				theBoard[i][j] = " ";
			}
		}
	}
	/**
	 * Parameterized constructor for the game
	 * @param playerXNum the player number for X
	 * @param playerONum the player number for O
	 */
	public TicGame(int playerXNum, int playerONum) {
		playerXNum = this.playerXNum;
		playerONum = this.playerONum;
		turnNum = -1;
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 3; j++) {
				theBoard[i][j] = " ";
			}
		}
	}
	/**
	 * This method makes a move on the board by setting it to X or O depending on player number
	 * @param playerNum the player number passed
	 * @param row the row number
	 * @param column the column number
	 * @return true if a move is made, false if no move is made
	 */
	public boolean choose(int playerNum, int row, int column) {
		if(playerNum == playerXNum && turnNum == playerNum) {
			theBoard[row][column] = "X";
			turnNum++;
			return true;
		}
		if(playerNum == playerONum && turnNum == playerNum) {
			theBoard[row][column] = "O";
			turnNum--;
			return true;
		}
		else {
			return false;
		}
	}
	/**
	 * Checks to see if the board is in a winning state
	 * @return true if winning, false if not
	 */
	public boolean winCheck() {
		//checking rows
		if(theBoard[0][0].equals(theBoard[0][1]) && theBoard[0][0].equals(theBoard[0][2]) && theBoard[0][0] != " ") {
			return true;
		}
		if(theBoard[1][0].equals(theBoard[1][1]) && theBoard[1][0].equals(theBoard[1][2]) && theBoard[1][0] != " ") {
			return true;
		}
		if(theBoard[2][0].equals(theBoard[2][1]) && theBoard[2][0].equals(theBoard[2][2]) && theBoard[2][0] != " ") {
			return true;
		}
		//checking columns
		if(theBoard[0][0].equals(theBoard[1][0]) && theBoard[0][0].equals(theBoard[2][0])&& theBoard[0][0] !=" ") {
			return true;
		}
		if(theBoard[0][1].equals(theBoard[1][1]) && theBoard[0][1].equals(theBoard[2][1])&& theBoard[0][1] != " ") {
			return true;
		}
		if(theBoard[0][2].equals(theBoard[1][2]) && theBoard[0][2].equals(theBoard[2][2])&& theBoard[0][2] != " ") {
			return true;
		}
		//checking diagonals
		if(theBoard[0][0].equals(theBoard[1][1]) && theBoard[0][0].equals(theBoard[2][2])&& theBoard[0][0] != " ") {
			return true;
		}
		if(theBoard[2][0].equals(theBoard[1][1]) && theBoard[2][0].equals(theBoard[0][2])&& theBoard[2][0] != " ") {
			return true;
		}
		else {
			return false;
		}
	}
	/**
	 * Sets the player numbers (1 and 2) to X and O
	 * X will always be player 1, O will always be player 2
	 * @param playerOne int representing player one
	 * @param playerTwo int representing player two
	 */
	public void setLetters(int playerOne, int playerTwo) {
		if(playerOne < playerTwo) {
			playerXNum = playerOne - playerOne + 1;
			playerONum = playerTwo - playerTwo + 2;
			turnNum = playerXNum;
		}
		if(playerTwo < playerOne) {
			playerXNum = playerTwo - playerTwo + 1;
			playerONum = playerOne - playerOne + 2;
			turnNum = playerXNum;
		}
		
	}
	public void setXnum(int xNum) {
		playerXNum = xNum;
	}
	public void setOnum(int oNum) {
		playerONum = oNum;
	}
	public void setPlayerOneName(String name) {
		playerOneName = name;
	}
	public void setPlayerTwoName(String name) {
		playerTwoName = name;
	}
	public String getPlayerOneName() {
		return playerOneName;
	}
	public String getPlayerTwoName() {
		return playerTwoName;
	}
	
	/**
	 * Prints out the board
	 * kept as one line for the messaging of server/client
	 * @return output ,which is a formatted string representation of the board.
	 */
	public String printBoard() {
		String output = "  " + theBoard[0][0] + "  |  " + theBoard[0][1]+ "  |  " + theBoard[0][2] + "\n" + "-----------------" + "\n" +"  " + theBoard[1][0] + "  |  " + theBoard[1][1]+ "  |  " + theBoard[1][2] + "\n" + "-----------------" + "\n" + "  " + theBoard[2][0] + "  |  " + theBoard[2][1]+ "  |  " + theBoard[2][2] + "\n";
		return output;
	}
	/**
	 * Checks the board to see if it is filled
	 * @param x ,int for the row
	 * @param y ,int for the column
	 * @return true if filled, false if not filled or illegal move
	 */
	public boolean checkBoard(int x, int y) {
		if(x < 0 || x > 2 || y < 0 || y > 2) {
			return false;
		}
		if(theBoard[x][y] == "X" || theBoard[x][y] == "O") {
			return true;
		}
		else {
			return false;
		}
	}
}
