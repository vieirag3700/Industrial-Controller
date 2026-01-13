#include <stdio.h>
#include "file.h"

int main(void) {
 
    int buffer[] = {8,5,7,1,0,4,6,9,5,4};
    int length = 10;         
    int tail = 7;
    int head = 4;  
    int n = 5;
    int array[n];
    int counter = 1;     

    int res = move_n_to_array(buffer, length, &tail, &head, n, array);
    
    if(res == 0){
		printf("\n %d.\n", res);
	}else{
		printf("\nO buffer é: %d", buffer[0]);
    	for (int i = 1; i < length; i++) {
			printf(",%d", buffer[i]);
        }
        printf("\n");
        printf("Return: %d. Os elementos que foram passados para o array são: %d", res, array[0]);
		while(counter < n){	
			printf(",%d", array[counter]);
			counter++;
		}
		printf("\n");
        printf("\n");
	}
    return 0;
}