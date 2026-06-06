#ifndef LEXAN
#define LEXAN

#define ID 300
#define NUM 301
#define BEGIN 400
#define END 401
#define NOT_FOUND -1
#define DONE 500

#include "symbolTable.h"
extern FILE * fp;
extern int lineno;
extern int type;
extern char ch;

int lexan();
void initLexan(char *fileName);
int lookup(char * lexeme);

#endif