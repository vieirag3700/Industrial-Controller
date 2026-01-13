#include <stdio.h>
#include "asm.h"

int main(void) {
    int queue[] = {1, 2, 3, 4, 5};
    int size = 5;
    int end = 3;
    int start = 2;
    int value;

    printf("\nThe original queue is: %d", queue[0]);

    for (int i = 1; i < size; i++) {
        printf(", %d", queue[i]);
    }


    int result = dequeue_value(queue, size, &end, &start, &value);

    printf("\nResult of dequeue operation: %d", result);
    printf("\nThe updated queue is: %d", queue[0]);

    for (int i = 1; i < size; i++) {
        printf(", %d", queue[i]);
    }

    printf("____Removed value: %d\n", value);

    return 0;
}
