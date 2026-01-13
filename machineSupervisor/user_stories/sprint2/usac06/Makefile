program: main.o call_func.o
	gcc main.o call_func.o -z noexecstack -o program

main.o: main.c asm.h
	gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

call_func.o: call_func.s asm.h
	gcc -g -Wall -Wextra -fanalyzer -c call_func.s -o call_func.o

clean:
	rm -f *.o program

run: program
	./program

