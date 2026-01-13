program: main.o file.o 
	gcc main.o file.o -z noexecstack -o program
          
main.o: main.c file.h
	gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o
          
file.o: file.s file.h
	gcc -g -Wall -Wextra -fanalyzer -c file.s -o file.o
	

clean:
	rm -f ∗.o program
          
run: program
	./program