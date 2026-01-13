#include "operationManager.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "machineController.h"

#define COLOR_RESET   "\033[0m"
#define COLOR_BOLD    "\033[1m"
#define COLOR_RED     "\033[31m"
#define COLOR_GREEN   "\033[32m"
#define COLOR_YELLOW  "\033[33m"
#define COLOR_BLUE    "\033[34m"
#define COLOR_MAGENTA "\033[35m"
#define COLOR_CYAN    "\033[36m"
#define COLOR_WHITE   "\033[37m"

#define STYLE_HEADER    COLOR_BOLD COLOR_BLUE
#define STYLE_SUCCESS   COLOR_BOLD COLOR_GREEN
#define STYLE_WARNING   COLOR_BOLD COLOR_YELLOW
#define STYLE_ERROR     COLOR_BOLD COLOR_RED
#define STYLE_INFO      COLOR_BOLD COLOR_CYAN

Operation operations[MAX_OPERATIONS];

void loadOperations(const char* filename) {
    FILE* file = fopen(filename, "r");
    if (file == NULL) {
        perror(STYLE_ERROR "Erro ao abrir o ficheiro de opera\u00e7\u00f5es" COLOR_RESET);
        exit(EXIT_FAILURE);
    }

    char line[100];
    int operationCount = 0;

    while (fgets(line, sizeof(line), file)) {
        if (operationCount >= MAX_OPERATIONS) {
            printf(STYLE_ERROR "N\u00famero m\u00e1ximo de opera\u00e7\u00f5es atingido." COLOR_RESET "\n");
            break;
        }

        char* token = strtok(line, ",");
        if (token != NULL) {
            operations[operationCount].id = atoi(token);
            token = strtok(NULL, ",");
            if (token != NULL) {
                strncpy(operations[operationCount].name, token, sizeof(operations[operationCount].name) - 1);
                operations[operationCount].name[strcspn(operations[operationCount].name, "\n")] = 0; // Remove newline
                operationCount++;
            }
        }
    }

    fclose(file);
    printf(STYLE_SUCCESS "Opera\u00e7\u00f5es carregadas com sucesso." COLOR_RESET "\n");
}

void showAvailableOperations() {
    printf("\n" STYLE_HEADER "=== Opera\u00e7\u00f5es Dispon\u00edveis ===" COLOR_RESET "\n\n");

    int found = 0;

    for (int i = 0; i < MAX_OPERATIONS; i++) {
        if (strlen(operations[i].name) > 0) {
            printf(STYLE_INFO "ID: %d" COLOR_RESET ", " STYLE_INFO "Nome: %s" COLOR_RESET "\n", operations[i].id, operations[i].name);
            found = 1;
        }
    }

    if (!found) {
        printf(STYLE_ERROR "Nenhuma opera\u00e7\u00e3o dispon\u00edvel." COLOR_RESET "\n");
    }
}

int findOperationById(int operation_id) {
    for (int i = 0; i < MAX_OPERATIONS; i++) {
        if (operations[i].id == operation_id) {
            return i;
        }
    }
    return -1;
}

void assignOperation() {
    printf("\n" STYLE_HEADER "=== Atribui\u00e7\u00e3o de Opera\u00e7\u00e3o ===" COLOR_RESET "\n\n");

    if (machine_count == 0) {
        printf(STYLE_ERROR "N\u00e3o h\u00e1 m\u00e1quinas dispon\u00edveis para atribuir opera\u00e7\u00f5es." COLOR_RESET "\n");
        return;
    }

    showAvailableMachines();
    printf("\n");

    int machine_id;
    int machine_index = -1;
    char input[100];

    do {
        printf(STYLE_WARNING "Digite o ID da m\u00e1quina para atribuir opera\u00e7\u00e3o ou 'C' para cancelar: " COLOR_RESET);
        scanf("%s", input);

        if (input[0] == 'C' || input[0] == 'c') {
            printf(STYLE_ERROR "Processo de atribui\u00e7\u00e3o cancelado." COLOR_RESET "\n");
            return;
        }

        if (sscanf(input, "%d", &machine_id) != 1) {
            printf(STYLE_ERROR "Entrada inv\u00e1lida. Tente novamente." COLOR_RESET "\n");
        } else {
            machine_index = findMachineById(machine_id);
            if (machine_index == -1) {
                printf(STYLE_ERROR "M\u00e1quina com ID %d n\u00e3o encontrada." COLOR_RESET "\n", machine_id);
            } else {
                break;
            }
        }
    } while (machine_index == -1);

    printf(STYLE_SUCCESS "M\u00e1quina selecionada: ID %d, Nome: %s" COLOR_RESET "\n", machines[machine_index].id, machines[machine_index].name);

    showAvailableOperations();
    printf("\n");

    int operation_id;
    int operation_index = -1;

    do {
        printf(STYLE_WARNING "Digite o ID da opera\u00e7\u00e3o para atribuir ou 'C' para cancelar: " COLOR_RESET);
        scanf("%s", input);

        if (input[0] == 'C' || input[0] == 'c') {
            printf(STYLE_ERROR "Processo de atribui\u00e7\u00e3o cancelado." COLOR_RESET "\n");
            return;
        }

        operation_id = strtol(input, NULL, 10);

        operation_index = findOperationById(operation_id);

        if (operation_index == -1) {
            printf(STYLE_ERROR "Opera\u00e7\u00e3o com ID %d n\u00e3o encontrada." COLOR_RESET "\n", operation_id);
        } else {
            break;
        }
    } while (operation_index == -1);

    printf(STYLE_SUCCESS "Opera\u00e7\u00e3o selecionada: %s" COLOR_RESET "\n", operations[operation_index].name);

    if (machines[machine_index].operation_count >= MAX_OPERATIONS) {
        printf(STYLE_ERROR "Erro: Esta m\u00e1quina j\u00e1 atingiu o limite de opera\u00e7\u00f5es." COLOR_RESET "\n");
        return;
    }

    machines[machine_index].operation_ids[machines[machine_index].operation_count] = operations[operation_index].id;
    machines[machine_index].operation_count++;

    printf(STYLE_SUCCESS "Opera\u00e7\u00e3o '%s' atribu\u00edda com sucesso \u00e0 m\u00e1quina '%s'." COLOR_RESET "\n", operations[operation_index].name, machines[machine_index].name);
}
