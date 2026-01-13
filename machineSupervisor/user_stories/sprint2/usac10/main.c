#include <stdio.h>
#include "asm.h"
extern int median(int* array, int size, int* me);


int main() {
    int me;  
    int n = 3;
    int array[] = {7, 15, 9};
    int* vec = array;

    printf("Array inicial: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", array[i]);
    }
    printf("\n");

    int res = median(vec, n, &me);

    printf("Resultado: %d, Mediana: %d\n", res, me);
    printf("Array ordenado: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", array[i]);
    }
    printf("\n");

    return 0;
}
