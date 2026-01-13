#ifndef OPERATIONMANAGER_H
#define OPERATIONMANAGER_H

typedef struct {
    int id;
    char name[50];
} Operation;

#define MAX_OPERATIONS 32

extern Operation operations[MAX_OPERATIONS];

void loadOperations(const char* filename);
void showAvailableOperations();
int findOperationById(int operation_id);
void assignOperation();

#endif // OPERATIONMANAGER_H
