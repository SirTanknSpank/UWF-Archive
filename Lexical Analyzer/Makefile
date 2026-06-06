CXX = gcc
CXXFLAGS = -g -Wall

objects = lexan.o main.o parser.o symbolTable.o

main: $(objects)
	$(CC) $(CFLAGS) $(SRCS) -o "$@" $(objects)

main.o: main.c parser.h
parser.o: parser.c parser.h lexan.h
lexan.o: lexan.c lexan.h symbolTable.h
symbolTable.o: symbolTable.c symbolTable.h

clean:
	rm -f $(objects) main 