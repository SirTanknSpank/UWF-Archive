#ifndef PARSER
#define PARSER
#include "lexan.h"

void assignStatement();
void match(int t);
void expression();
void term();
void factor();
void launch();
extern int lookahead;
#endif