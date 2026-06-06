#include <stdio.h>
#include <ctype.h>
#include <string.h>
#include <stdlib.h>
#include"lexan.h"

FILE * fp;
int lineno = 1;
int type;
char ch;

void initLexan(char* fileName){
  fp = fopen(fileName, "r");
  if(fp == NULL){
    printf("Error! File does not exist!\n\n");
    exit(1);
  }
}
int lexan(){
  char idLexeme[300] = "";
  char numLexeme[300] = "";
  int numLength = 0;
  int idLength = 0;
  while(1){
    ch = fgetc(fp);
    if(ch == ' ' || ch == '\t'){
      ;//nothing lol
    }
    else if(ch == '\n'){
      lineno++;
    }
    else if(ch == '~'){
      while(ch != '\n'){
        ch = fgetc(fp);
      }
      ungetc(ch, fp);
    }
    else if(isdigit(ch)){
      while(isdigit(ch)){
        strncat(numLexeme, &ch, 1); 
        numLength++;
        ch = fgetc(fp);
      }
      ungetc(ch, fp);
      strncat(numLexeme, &ch, 1);
      return NUM;
    }
    else if(isalpha(ch)){
      while(isalpha(ch) || isdigit(ch) || ch == '_' || ch == '.'){
        if(idLength > 0  && idLexeme[idLength - 1] == '_' && ch == '_'){
          printf("Syntax Error! Too many '_' on line %d\n\n", lineno);
          fclose(fp);
          exit(1);
        
        }
        strncat(idLexeme, &ch, 1);
        idLength++;
        if(strcmp(idLexeme, "begin") == 0){
          return BEGIN;
        }
        else if(strcmp(idLexeme, "end.") == 0){
          return END;
        }
        ch = fgetc(fp);
      }
      if(idLength >= 1 && idLexeme[idLength - 1] == '_'){
        printf("Syntax Error! Identifier can't end with '_' on line %d\n\n", lineno);
        fclose(fp);
        exit(1);
      }
      type = lookup(idLexeme);
      if(type == NOT_FOUND){
        insert(ID, idLexeme);
        ungetc(ch, fp);
        return ID;
      }
      ungetc(ch, fp);
      return type;
    }
    else if(ch == EOF){
      return DONE;
    }
    else{
      if(ch== '_'){
        printf("Syntax Error! ID can't start with '_' on line %d\n\n", lineno);
        fclose(fp);
        exit(1);
      }
      return ch;
    }
  }
}

int lookup(char *lexeme){
  struct node* match = search(lexeme);

  if(match == NULL){
    return NOT_FOUND;
  }
  else{
    return match->key;
  }
}
