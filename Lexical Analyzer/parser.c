#include <stdio.h>
#include <stdlib.h>
#include "parser.h"

char* fName;
int lookahead;
/*
  Starting the parser  
*/
void launch(){
  lookahead = lexan();
  //checks for begin at the start
  if(lookahead != BEGIN){
    printf("Syntax Error! 'begin' expected at line %d.\n\n", lineno);
    fclose(fp);
    exit(1);
  }
  else{
    match(BEGIN);
    while(lookahead != END){
      if(lookahead != BEGIN){
        assignStatement();
      }
      if(lookahead == END){
        printf("Done!\n");
        print();
        fclose(fp);
        exit(0);
      }
    }
  }
}

void assignStatement(){
  match(ID);
  if(lookahead != '='){
    printf("Syntax Error! Expected '=' on line %d\n\n", lineno);
    fclose(fp);
    exit(1);
  }
  else{
    match(lookahead);
    expression();
    match(';');
  }
}
void expression(){
  term();
  while(lookahead == '-' || lookahead == '+'){
    match(lookahead);
    term();
  }
}
void term(){
  factor();
  while(lookahead == '*' || lookahead =='/'){
    match(lookahead);
    factor();
  }
}
void factor(){
  if(lookahead == ID){
    match(ID);
  }
  else if(lookahead == NUM){
    match(NUM);
  }
  else if(lookahead == '('){
    match('(');
    expression();
    match(')');
  }
  else{
    printf("%d\n", lookahead);
    printf("Syntax Error! Expected '(' on line %d\n\n", lineno);
    fclose(fp);
    exit(1);
  }
}
void match(int t){
  if (lookahead == t){
    lookahead = lexan();
  }
  else{
    printf("Syntax Error! Expected ')' on line %d\n\n", lineno);
    fclose(fp);
    exit(1);
  }
}