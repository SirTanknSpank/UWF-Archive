#include <stdio.h>
#include <string.h>
#include <ctype.h> 
#include <stdlib.h>
#include "symbolTable.h"

struct node *head = NULL;
struct node *current = NULL;

/*
  Inserting a symbol into the table
*/
void insert(int key, char* symbol){
  struct node *link = (struct node*) malloc(sizeof(struct node));
  link->key = key;
  strcpy(link->symbol, symbol);
  link->next = head;
  head = link;
}

/*
  Searches for an entry within the table.
*/
struct node* search(char * symbol){
  struct node* current = head;
  if(head == NULL){
    return NULL;
  }
  while(strcmp(current->symbol, symbol) != 0){
    if(current-> next == NULL){
      return NULL;
    }
    else{
    current = current->next;
    }
  }
  return current;
}

void print(){
  struct node *point = head;
  printf("Identifiers Found: ");

  while(point != NULL){
    printf("%s ", point->symbol);
    point = point->next;
  }
  printf("\n\n");
}

