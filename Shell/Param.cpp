#include "Param.hpp"
#include <iostream>
#include <string.h>
#include <stdio.h>
using namespace std;

Param::Param(){
  inputRedirect = outputRedirect = NULL;
  background = 0;
  argumentCount = 0;
  debugMode = 0;
}

void Param::addArgument(char* name){
  
  argumentVector[argumentCount] = name;
  argumentCount++;

}



void Param::setInputRedirect(char* newInputRedirect){
  inputRedirect = newInputRedirect;
}

void Param::setOutputRedirect(char* newOutputRedirect){
  outputRedirect = newOutputRedirect;
}

void Param::setBackground(int newBackground){
  background = newBackground;
}

char* Param::getInputRedirect(){
  return inputRedirect;
}

char* Param::getOutputRedirect(){
  return outputRedirect;
}

int Param::getBackground(){
  return background;
}

void Param::readInput(char* Input){
	char* token;
	token = strtok(Input, " \t\n");
      
      while(token != nullptr){
      	if(argCountChecker() == 1){
       		return;
      	}
      	if ((token[0] == '>') && (token[1] == '\0'))
      	{
	      cout << "File name for output redirection unspecified." << endl;
      	}
      	else if (token[0] == '>')
      	{
	      token += 1;
	      setOutputRedirect(token);
      	}

      	else if ((token[0] == '<') && (token[1] == '\0'))
      	{
              cout << "File name for input redirection unspecified." << endl;
      	}
      	else if (token[0] == '<')
      	{
              token += 1;
              setInputRedirect(token);
      	}
      	else if (token[0] == '&')
      	{
              setBackground(1);
      	}
      	else
    	addArgument(token);

      	token = strtok(0, " \t\n");
 
      };
    if(debugMode == 1){
          printParams();
        }
}

void Param::debugCheck(int checker){ /*simple check for debug mode */
  if(checker == 1){
    debugMode = 1;
  }
  else{
    debugMode = 0;
  }
}

bool Param::argCountChecker(){
  if(argumentCount >= 32){
    cout << "ERROR: Too many arguments" << endl;
    return 1;
  }
  else{
    return 0;
  }
}

void Param::flushVector(){ /* empties the argument vector as well as the input/output */
  for(int i = argumentCount; i > 0; i--){
    argumentVector[i-1] = NULL;
    argumentCount--;
  }
  inputRedirect = outputRedirect = NULL;
  background = 0;
}
void Param::printParams(){
  cout << "InputRedirect: [" <<((inputRedirect != NULL) ? inputRedirect : "NULL" )<< "]" << endl << "OutputRedirect: [" << ((outputRedirect != NULL) ? outputRedirect :      "NULL") << "]" << endl << "Background: [" << background << "]" << endl << "ArgumentCount: [" << argumentCount << "]" << endl;
  
  for (int i = 0; i < argumentCount; i++){
   cout << "ArgumentVector[" << i << "]: [" << argumentVector[i] << "]" << endl;
  }
}

char** Param::getArgVector(){
  return argumentVector;
}