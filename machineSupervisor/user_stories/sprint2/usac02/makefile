CC = gcc
CFLAGS = -g -Wall -Wextra -fanalyzer

all: main

main: main.o asm.o
	$(CC) $(CFLAGS) main.o asm.o -o main

main.o: main.c asm.h
	$(CC) $(CFLAGS) -c main.c -o main.o

asm.o: asm.s
	$(CC) $(CFLAGS) -c asm.s -o asm.o

run: main
	./main

clean:
	rm -f *.o main
