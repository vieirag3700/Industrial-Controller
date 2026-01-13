main: main.o asm.o asm2.o
	gcc main.o asm.o asm2.o -z noexecstack -o main

main.o: main.c asm.h
	gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

asm.o: asm.s asm.h
	gcc -g -Wall -Wextra -fanalyzer -c asm.s -o asm.o
asm2.o: asm2.s asm.h
	gcc -g -Wall -Wextra -fanalyzer -c asm2.s -o asm2.o
clean:
	rm -f ∗.o main

run: main
	./main