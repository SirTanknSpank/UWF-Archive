**# Running the Program**. Make sure all of the .java and .class files are in the same directory as run.bat. Clicking on run.bat should launch the command prompt with the programs open.

User Input: The user will be able to interact with each client window when it opens. The server will respond to exactly three commands. These commands are case sensitive. Only the hello command has a space between the command and the name.


&#x09;**hello (name)** – this will tell the server that one client is ready. This needs to be done on both clients in order to start. Name can be any string.

&#x09;**choose(int)(int)(int)** – chooses a place to make a move. The first int is the player number, which can be one or two. The second and third integers can be 0,1, or 2. Corresponding to each row and column of the board. If the player number or row/column is invalid, it will output an error message and allow the user to try again.

&#x09;**quit** – this will exit the client.

Unfortunately, the program is unfinished. The server will send updates to each client but those will not show until AFTER an input sequence has gone through. A message is added to the start of the client stating that hitting enter will properly update the game by showing what the server has sent. As a result, each command requires you to hit enter twice.



**# Output**: All output goes to the server console, or client consoles respectively. The server console output simply lists what commands it receives. 

