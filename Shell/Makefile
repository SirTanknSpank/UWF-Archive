CC = g++
CXXFLAGS = -g -Wall

objects = myshell.o Param.o

myshell:$(objects)
	$(CC) $(CXXFLAGS) -o $@ $(objects)

myshell.o: myshell.cpp Param.cpp Param.hpp
Param.o: Param.cpp Param.hpp

clean:
	rm -f $(objects)