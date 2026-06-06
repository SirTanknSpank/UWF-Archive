#ifndef SYMBOLTABLE
#define SYMBOLTABLE

struct node{
  char symbol[300];
  int key;
  struct node * next;
};

extern struct node * head;
extern struct node *current;

void insert(int tokenType, char * symbol);
struct node* search(char* symbol);
void print();
void tableInit();

#endif