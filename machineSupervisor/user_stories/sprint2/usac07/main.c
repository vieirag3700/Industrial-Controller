#include <stdio.h>
#include "file.h"

int main(void) {
 
    int buffer[10] = {7,8,9,3,2,4,1,2,2,6};   
    int length = 10;         
    int tail = 8;    
    int head = 7;         

    int res = get_n_element(buffer, length, &tail, &head);

    printf("\n O numero de elementos no buffer é %d.\n", res);
 
    return 0;
}