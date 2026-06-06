#include <stdio.h>
#include "parser.h"

int main(int argc, char *argv[]) {
  if(argc > 2){
    printf("Too many arguments!");
  }
  
  if(argc == 2){
    printf("Checking validity of %s\n", argv[1]);
    initLexan(argv[1]);
    launch();
  }
    
  else{
    printf("Too few arguments! Try adding a file name!\n");
  }
  
  return 0;
}