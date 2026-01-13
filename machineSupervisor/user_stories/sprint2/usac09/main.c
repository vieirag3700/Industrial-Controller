#include <stdio.h>
#include "asm.h"

int main() {
	
	char order;   
	do {
		printf("Do you want to sort in ascending order(1) or in descending order(0)? \n");
		scanf("%hhd", &order);
		
		if(order != 1 && order != 0){
			
			printf("Invalid choice.\n");
			
		}
		
	} while (order != 1 && order != 0);
			
	
	
	int n = 8;
	int array[] = {1, 18, 47, 96, 54, 69, 12, 6};
	int* vec = array;
	
	int res = sort_array(vec, n, order);
	
	printf("%d\n", res);
	printf("The Ordered Array is: \n{");
	for (int i = 0; i < n; i++) {
		printf("%d ", *(vec + i));
	}
	printf("}\n");

	
	return 0;
	
}
