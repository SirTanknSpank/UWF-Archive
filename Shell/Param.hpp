#ifndef PARAM_HPP
#define PARAM_HPP
#define MAXARGS 32

class Param{

private:
char *inputRedirect; /*File name or NULL*/
char *outputRedirect; /*File or Null*/
int background; /* 0 or 1*/
int argumentCount; /* # of tokens in argument vector */
char *argumentVector[MAXARGS]; /*array of strings*/
int debugMode; /*0 or 1*/

public:
Param();
char** getArguments();
void setInputRedirect(char* newInputRedirect);
void setOutputRedirect(char* newOutputRedirect);
void addArgument(char* name);
void readInput (char* Input);
void setBackground(int newBackground);
char* getInputRedirect();
char* getOutputRedirect();
int getBackground();
void printParams();
void flushVector();
void debugCheck(int checker);
bool argCountChecker();
char** getArgVector();


};


#endif