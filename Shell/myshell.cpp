#include <iostream>
#include "Param.hpp"
#include <string.h>
#include <stdio.h>
#include <unistd.h>
#include <sys/wait.h>
#include <fstream>

using namespace std;

int main(int argc, char ** argv) {
  bool isRun = true;
  pid_t pid;
  char* input = new char[9999];
  int debugMode = 0;
  Param p;
  int status;
  for(int i = 0; i < argc; ++i){
    char* argument = argv[i];
    if(strcmp(argument, "-Debug") == 0){
        debugMode = 1;
      }
  }
  
  p.debugCheck(debugMode); //checks for debug mode before the shell is launched
  while(isRun){
    pid = waitpid(-1, &status, WNOHANG);
    
    cout << "$$$ ";
    cin.getline(input, 9999);
    p.readInput(input);
    pid = fork();
    if(pid != 0){
      //cout << "Random parent text" << endl; //old debug line
    }
    else if (pid == 0){
      if(p.getOutputRedirect() != NULL){
        p.addArgument(NULL); 
        freopen(p.getOutputRedirect(),"w", stdout);
        execvp(p.getArgVector()[0], p.getArgVector());
        exit(1);
      }
      else if(p.getInputRedirect() != NULL){
        p.addArgument(NULL); 
        freopen(p.getInputRedirect(), "r", stdin);
        execvp(p.getArgVector()[0], p.getArgVector());
        exit(1);
      }
      else{
        p.addArgument(NULL); 
        execvp(p.getArgVector()[0], p.getArgVector());  
        exit(1);
      }

    }
    if(p.getBackground() != 1){
      pid = waitpid(pid, &status, 0);
    }

    p.flushVector(); /* acts VERY funky without this, beware! */

    
    if(strcmp(input, "exit") == 0){ 
      isRun = false;
    }
      
  }
}


