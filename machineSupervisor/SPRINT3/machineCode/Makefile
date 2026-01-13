program: main.o machManager.o machineController.o operationManager.o utils.o format_command.o get_number_binary.o extract_data.o median.o sort_array.o
	gcc main.o machManager.o machineController.o operationManager.o utils.o format_command.o get_number_binary.o extract_data.o median.o sort_array.o -o program

main.o: main.c machManager.h machineController.h file.h utils.h operationManager.h
	gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

machManager.o: machManager.c machManager.h machineController.h file.h operationManager.h
	gcc -g -Wall -Wextra -fanalyzer -c machManager.c -o machManager.o

machineController.o: machineController.c machineController.h operationManager.h file.h utils.h
	gcc -g -Wall -Wextra -fanalyzer -c machineController.c -o machineController.o

operationManager.o: operationManager.c operationManager.h machineController.o
	gcc -g -Wall -Wextra -fanalyzer -c operationManager.c -o operationManager.o
	
utils.o: utils.c utils.h 
	gcc -g -Wall -Wextra -fanalyzer -c utils.c -o utils.o

format_command.o: format_command.s
	as -g format_command.s -o format_command.o

get_number_binary.o: get_number_binary.s
	as -g get_number_binary.s -o get_number_binary.o

extract_data.o: extract_data.s
	as -g extract_data.s -o extract_data.o

median.o: median.s
	as -g median.s -o median.o

sort_array.o: sort_array.s
	as -g sort_array.s -o sort_array.o

clean:
	rm -f *.o program

run: program
	./program
