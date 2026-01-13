#ifndef MACHINECONTROLLER_H
#define MACHINECONTROLLER_H

#include "operationManager.h"
#include "machManager.h"

extern Machine* machines;
extern int machine_count;

void resizeMachines();
int compareMachinesById(const void *a, const void *b);
void showAvailableMachines();
int findMachineById(int id);
int isMachineIdExist(int id);
void removeMachine();
void checkMachineStatus();
void exportMachineOperations();
void showMachineMenu(Machine* machine);
void addMachine();
void controlMachine(int fd, Machine* machine);
void controlMachines(int fd);
void processCommandForMachine(Machine* machine, const char* command, int fd);
void instructMachines(int fd);
void allocateMachines();
void freeMachines();
void clearInputBuffer();
#endif // MACHINECONTROLLER_H
