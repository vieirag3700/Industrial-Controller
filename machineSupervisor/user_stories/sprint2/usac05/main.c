#include <stdio.h>
#include "asm.h"

int main(void) {
    int queue[] = {1, 2, 3, 4, 5};
    int size = 5;
    int start = 0;
    int end = 4;
    int value = 100;

    printf("\nThe original queue is: %d", queue[0]);

    for (int i = 1; i < size; i++) {
        printf(", %d", queue[i]);
    }

    int result = enqueue_value(queue, size, &start, &end, value);

    printf("\nResult of enqueue operation: %d", result);
    printf("\nThe updated queue is: %d", queue[0]);


    for (int i = 1; i < size; i++) {
        printf(", %d", queue[i]);
    }

    return 0;
}
