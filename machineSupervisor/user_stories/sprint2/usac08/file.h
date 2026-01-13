#ifndef FILE_H
#define FILE_H

int move_n_to_array(int* buffer, int length, int *tail, int *head, int n, int* array);

int dequeue_value_aletered(int* buffer, int length, int* tail, int* head, int *value);

int enqueue_value_altered2(int* buffer, int length, int* tail, int* head, int value);

#endif