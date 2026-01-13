program: main.o asm.o asm1.o
	gcc main.o asm.o asm1.o -z noexecstack -o program

main.o: main.c asm.h
	gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

asm.o: asm.s asm.h
	gcc -g -Wall -Wextra -fanalyzer -c asm.s -o asm.o

asm1.o: asm1.s asm.h
	gcc -g -Wall -Wextra -fanalyzer -c asm1.s -o asm1.o

clean:
	rm -f *.o program

run: program
	./program
