#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <ctype.h>
#include <unistd.h>
#include <stdbool.h>
#include "machineController.h"
#include "utils.h"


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
#define STYLE_HIGHLIGHT COLOR_BOLD COLOR_MAGENTA


//void printHeader(const char* text) {
//    int len = strlen(text);
//    printf("\n%s┌%.*s┐%s\n", STYLE_HEADER, len + 2, "────────────────────────────────────────");
//    printf("│ %s %s│\n", text, " ");
//    printf("└%.*s┘%s\n\n", len + 2, "────────────────────────────────────────", COLOR_RESET);
//}

// Function to print a success message
void printSuccess(const char* text) {
    printf("%s✓ %s%s\n", STYLE_SUCCESS, text, COLOR_RESET);
}

// Function to print a warning message
void printWarning(const char* text) {
    printf("%s⚠ %s%s\n", STYLE_WARNING, text, COLOR_RESET);
}

// Function to print an error message
void printError(const char* text) {
    printf("%s✗ %s%s\n", STYLE_ERROR, text, COLOR_RESET);
}

Machine *machines = NULL;
int machine_count = 0;
int machine_capacity = INITIAL_MACHINE_CAPACITY;


// Strings para Status
const char* status_strings[STATUS_COUNT] = {"OFF", "ON", "OP"};

// Função para redimensionar o array de máquinas
void resizeMachines() {
    machine_capacity *= 2; // Dobra a capacidade
    machines = (Machine *)realloc(machines, machine_capacity * sizeof(Machine));
    if (machines == NULL) {
        printf("Erro ao alocar memória para as máquinas.\n");
        exit(1); // Termina o programa em caso de falha de alocação
    }
}

void clearInputBuffer() {
    while (getchar() != '\n'); // Limpa o buffer até a nova linha
}

// Função para comparar máquinas por ID
int compareMachinesById(const void *a, const void *b) {
    Machine *machineA = (Machine *)a;
    Machine *machineB = (Machine *)b;
    return (machineA->id - machineB->id);
}

// Função para exibir as máquinas disponíveis e as operações atribuídas, ordenadas por ID
void showAvailableMachines() {
    qsort(machines, machine_count, sizeof(Machine), compareMachinesById);

    printf("\n%s=== Máquinas Disponíveis ===%s\n\n", STYLE_HEADER, COLOR_RESET);

    // Table header
    printf("%s%-5s | %-20s | %-25s | %-30s%s\n",
           STYLE_HEADER, "ID", "Nome", "Status", "Operações Atribuídas", COLOR_RESET);
    printf("─────────────────────────────────────────────────────────────────────────────\n");

    for (int i = 0; i < machine_count; i++) {
        const char* status;
        const char* status_color;

        // Define status color and text
        if (strcmp(machines[i].state, "ON") == 0) {
            status = "Pronta para Operar";
            status_color = COLOR_YELLOW;
        } else if (strcmp(machines[i].state, "OFF") == 0) {
            status = "Desligada";
            status_color = COLOR_RED;
        } else if (strcmp(machines[i].state, "OP") == 0) {
            status = "Em Operação";
            status_color = COLOR_GREEN;
        } else {
            status = "Estado Desconhecido";
            status_color = COLOR_WHITE;
        }

        // Print machine ID and name
        printf("%s%-5d%s | %s%-20s%s | %s%-25s%s | ",
               STYLE_INFO, machines[i].id, COLOR_RESET,
               STYLE_HIGHLIGHT, machines[i].name, COLOR_RESET,
               status_color, status, COLOR_RESET);

        // Print operations
        if (machines[i].operation_count > 0) {
            for (int j = 0; j < machines[i].operation_count; j++) {
                int operation_id = machines[i].operation_ids[j];
                int operation_index = findOperationById(operation_id);
                if (operation_index != -1) {
                    printf("%s%d - %s%s",
                           STYLE_INFO, operation_id,
                           operations[operation_index].name,
                           COLOR_RESET);
                    if (j < machines[i].operation_count - 1) {
                        printf(", ");
                    }
                }
            }
        } else {
            printf("%sSem operações atribuídas%s", COLOR_WHITE, COLOR_RESET);
        }
        printf("\n");
    }
    printf("\n");
}


void displayMachineDetails(Machine* m) {
    printf("\n%s=== Detalhes da Máquina ===%s\n\n", STYLE_HEADER, COLOR_RESET);

    printf("%s%-20s:%s %d\n", STYLE_INFO, "ID", COLOR_RESET, m->id);
    printf("%s%-20s:%s %s\n", STYLE_INFO, "Nome", COLOR_RESET, m->name);

    // Temperature display with color coding
    printf("%s%-20s:%s %.2f°C ", STYLE_INFO, "Temperatura Atual", COLOR_RESET, m->current_temp);
    if (m->current_temp < m->temp_min || m->current_temp > m->temp_max) {
        printf("%s(Fora do intervalo: %.2f°C - %.2f°C)%s\n",
               STYLE_WARNING, m->temp_min, m->temp_max, COLOR_RESET);
    } else {
        printf("%s(Intervalo: %.2f°C - %.2f°C)%s\n",
               STYLE_SUCCESS, m->temp_min, m->temp_max, COLOR_RESET);
    }

    // Humidity display with color coding
    printf("%s%-20s:%s %.2f%% ", STYLE_INFO, "Humidade Atual", COLOR_RESET, m->current_hum);
    if (m->current_hum < m->hum_min || m->current_hum > m->hum_max) {
        printf("%s(Fora do intervalo: %.2f%% - %.2f%%)%s\n",
               STYLE_WARNING, m->hum_min, m->hum_max, COLOR_RESET);
    } else {
        printf("%s(Intervalo: %.2f%% - %.2f%%)%s\n",
               STYLE_SUCCESS, m->hum_min, m->hum_max, COLOR_RESET);
    }

    printf("%s%-20s:%s %d\n", STYLE_INFO, "Buffer Circular", COLOR_RESET, m->circular_buffer_length);
    printf("%s%-20s:%s %d\n", STYLE_INFO, "Janela Mediana", COLOR_RESET, m->median_window_length);

    // Status with color coding
    const char* status_color;
    const char* status_text;
    if (strcmp(m->state, "ON") == 0) {
        status_color = COLOR_YELLOW;
        status_text = "Pronta para Operar";
    } else if (strcmp(m->state, "OFF") == 0) {
        status_color = COLOR_RED;
        status_text = "Desligada";
    } else if (strcmp(m->state, "OP") == 0) {
        status_color = COLOR_GREEN;
        status_text = "Em Operação";
    } else {
        status_color = COLOR_WHITE;
        status_text = "Estado Desconhecido";
    }
    printf("%s%-20s:%s %s%s%s\n", STYLE_INFO, "Status", COLOR_RESET, status_color, status_text, COLOR_RESET);

    // Operations display
    printf("%s%-20s:%s ", STYLE_INFO, "Operações", COLOR_RESET);
    if (m->operation_count == 0) {
        printf("%sSem operações atribuídas%s\n", COLOR_WHITE, COLOR_RESET);
    } else {
        printf("\n");
        for (int i = 0; i < m->operation_count; i++) {
            int operation_index = findOperationById(m->operation_ids[i]);
            if (operation_index != -1) {
                printf("   %s• %d - %s%s\n",
                       STYLE_SUCCESS, m->operation_ids[i],
                       operations[operation_index].name, COLOR_RESET);
            }
        }
    }
    printf("\n");
}
// Função para encontrar uma máquina pelo ID
int findMachineById(int id) {
    for (int i = 0; i < machine_count; i++) {
        if (machines[i].id == id) {
            return i;
        }
    }
    return -1;
}

// Função para verificar se o ID da máquina já existe
int isMachineIdExist(int id) {
    for (int i = 0; i < machine_count; i++) {
        if (machines[i].id == id) {
            return 1;  // Retorna 1 se o ID já existir
        }
    }
    return 0;  // Retorna 0 se o ID não existir
}
bool canRemoveMachine(Machine* machine) {
    // Verifica se a máquina está ligada (ON) ou em operação (OP)
    if (strcasecmp(machine->state, "ON") == 0 || strcasecmp(machine->state, "OP") == 0) {
        printf("%sMáquina %d - %s não pode ser removida pois está em estado %s.%s\n",
               STYLE_ERROR, machine->id, machine->name, machine->state, COLOR_RESET);
        printf("%sDesligue a máquina (OFF) antes de removê-la.%s\n",
               STYLE_WARNING, COLOR_RESET);
        return false;
    }
    return true;
}

// Função para adicionar a máquina ao sistema
void addMachine() {
	printf("\n");
	if (machine_count >= machine_capacity) {
        resizeMachines();
    }

    Machine new_machine;


    for (int i = 0; i < MAX_OPERATIONS; i++) {
        new_machine.operation_ids[i] = -1;
    }
    new_machine.operation_count = 0;

    char input[100];
    int valid = 0;
    int id;


    printf(STYLE_INFO "Insira o ID da nova máquina: " COLOR_RESET);

//Garante que o numero inserido é positivo
    while (1) {
        if (scanf("%d", &id) != 1 || id < 0) {
            printf(STYLE_WARNING "Apenas número positivos são suportados, volte a inserir: " COLOR_RESET);
            while (getchar() != '\n'); // Limpa o buffer de entrada
        } else {
            // Verifica se o ID já existe
            int id_exists = 0;
            for (int i = 0; i < machine_count; i++) {
                if (machines[i].id == id) {
                    id_exists = 1;
                    break;
                }
            }

            if (id_exists) {
                printf(STYLE_WARNING "ALERTA: O ID %d já existe. Por favor, insira um ID único.\n", id);
            } else {
                new_machine.id = id;  // Atribui o ID à nova máquina
                while (getchar() != '\n'); // Limpa qualquer caractere residusal no buffer
                break;
            }
        }
    }

    // Solicitar o nome da máquina
    printf(STYLE_INFO "Digite o nome da máquina: " COLOR_RESET);
    fgets(new_machine.name, sizeof(new_machine.name), stdin);
    new_machine.name[strcspn(new_machine.name, "\n")] = 0; // Remove o '\n' que o fgets captura

    // Solicitar e validar temperaturas
    valid = 0;
    do {
        printf(STYLE_INFO "Digite a temperatura mínima: " COLOR_RESET);
        fgets(input, sizeof(input), stdin);
        // Remover o '\n' que o fgets pode adicionar
        input[strcspn(input, "\n")] = 0;

        if (!isFloatNumber(input)) {
            printf(STYLE_WARNING "ALERTA: Entrada inválida para temperatura mínima. Insira um número.\n" COLOR_RESET);
            continue;
        }
        new_machine.temp_min = strtof(input, NULL);

        printf(STYLE_INFO "Digite a temperatura máxima: " COLOR_RESET);
        fgets(input, sizeof(input), stdin);
        input[strcspn(input, "\n")] = 0;  // Remove o '\n' extra

        if (!isFloatNumber(input)) {
            printf(STYLE_WARNING "ALERTA: Entrada inválida para temperatura máxima. Insira um número.\n" COLOR_RESET);
            continue;
        }
        new_machine.temp_max = strtof(input, NULL);

        if (new_machine.temp_max < new_machine.temp_min) {
            printf(STYLE_WARNING "ALERTA: A temperatura máxima deve ser maior ou igual à mínima.\n" COLOR_RESET);
        } else {
            valid = 1; // Temperaturas válidas
        }
    } while (!valid); // Repete até as temperaturas serem válidas

    // Solicitar e validar humidades
    valid = 0;
    do {
        printf(STYLE_INFO "Digite a humidade mínima (0-100%%): " COLOR_RESET);
        fgets(input, sizeof(input), stdin);
        input[strcspn(input, "\n")] = 0;  // Remove o '\n' extra

        if (!isFloatNumber(input)) {
            printf(STYLE_WARNING "ALERTA: Entrada inválida para humidade mínima. Insira um número.\n" COLOR_RESET);
            continue;
        }
        new_machine.hum_min = strtof(input, NULL);

        printf(STYLE_INFO "Digite a humidade máxima (0-100%%): " COLOR_RESET);
        fgets(input, sizeof(input), stdin);
        input[strcspn(input, "\n")] = 0;  // Remove o '\n' extra

        if (!isFloatNumber(input)) {
            printf(STYLE_WARNING "ALERTA: Entrada inválida para humidade máxima. Insira um número.\n" COLOR_RESET);
            continue;
        }
        new_machine.hum_max = strtof(input, NULL);

        if (new_machine.hum_max < new_machine.hum_min || new_machine.hum_max > 100 || new_machine.hum_min < 0) {
            printf(STYLE_WARNING "ALERTA: A humidade máxima deve estar entre 0 e 100 e ser maior ou igual à mínima.\n" COLOR_RESET);
        } else {
            valid = 1; // Humidades válidas
        }
    } while (!valid); // Repete até as humidades serem válidas

    // Solicitar e validar comprimento do buffer circular
    valid = 0;
    do {
        printf(STYLE_INFO "Digite o comprimento do buffer circular: " COLOR_RESET);
        fgets(input, sizeof(input), stdin);
        input[strcspn(input, "\n")] = 0;  // Remove o '\n' extra

        if (!isNumber(input)) {
            printf(STYLE_WARNING "ALERTA: Entrada inválida. Insira um número inteiro positivo.\n" COLOR_RESET);
            continue;
        }

        new_machine.circular_buffer_length = strtol(input, NULL, 10);
        if (new_machine.circular_buffer_length <= 0) {
            printf(STYLE_WARNING "ALERTA: O comprimento do buffer deve ser um número positivo.\n" COLOR_RESET);
        } else {
            valid = 1; // Comprimento do buffer válido
        }
    } while (!valid); // Repete até o comprimento do buffer ser válido

    // Solicitar e validar comprimento da janela da mediana móvel
    valid = 0;
    do {
        printf(STYLE_INFO "Digite o comprimento da janela da mediana móvel: " COLOR_RESET);
        fgets(input, sizeof(input), stdin);
        input[strcspn(input, "\n")] = 0;  // Remove o '\n' extra

        if (!isNumber(input)) {
            printf(STYLE_WARNING "ALERTA: Entrada inválida. Insira um número inteiro positivo.\n" COLOR_RESET);
            continue;
        }

         new_machine.median_window_length = strtol(input, NULL, 10);
        if (new_machine.median_window_length <= 0) {
            printf(STYLE_WARNING "ALERTA: O comprimento da janela deve ser um número positivo.\n" COLOR_RESET);
        } else if (new_machine.median_window_length > new_machine.circular_buffer_length) {
            printf(STYLE_WARNING "ALERTA: O comprimento da janela da mediana móvel não pode ser maior que o comprimento do buffer circular.\n" COLOR_RESET);
        } else {
            valid = 1; // Comprimento da janela válido
        }
    } while (!valid); // Repete até o comprimento da janela ser válido

	// Inicializar outros atributos da máquina
	strncpy(new_machine.state, "ON", sizeof(new_machine.state) - 1); // Estado inicial "ON"
	new_machine.state[sizeof(new_machine.state) - 1] = '\0'; // Garantir terminação nula
    new_machine.current_temp = new_machine.temp_min;  // Inicializa a temperatura atual como a mínima
    new_machine.current_hum = new_machine.hum_min;    // Inicializa a humidade atual como a mínima
    new_machine.timestamp = time(NULL);

    machines[machine_count] = new_machine;
    machine_count++;

    // Confirmação da criação da máquina
    printf(STYLE_SUCCESS "\nMáquina adicionada com sucesso:\n" COLOR_RESET);
    printf(STYLE_INFO"ID: %d, Nome: %s\n" COLOR_RESET, new_machine.id, new_machine.name);
    printf(STYLE_INFO"Temperatura: %.2f°C - %.2f°C\n"COLOR_RESET, new_machine.temp_min, new_machine.temp_max);
    printf(STYLE_INFO"Humidade: %.2f%% - %.2f%%\n"COLOR_RESET, new_machine.hum_min, new_machine.hum_max);
    printf(STYLE_INFO"Comprimento do Buffer Circular: %d\n"COLOR_RESET, new_machine.circular_buffer_length);
    printf(STYLE_INFO"Comprimento da Janela da Mediana Móvel: %d\n" COLOR_RESET, new_machine.median_window_length);
    printf("\n");
    printf("\n");
}

// Função para remover uma máquina
void removeMachine() {
    printf("\n");
    if (machine_count == 0) {
        printf("%sNão há máquinas para remover.%s\n", STYLE_WARNING, COLOR_RESET);
        return;
    }

    showAvailableMachines();
    printf("\n");

    int machine_id;
    int machine_index = -1;
    char cancel_choice;

    // Cabeçalho do processo de remoção
    printf("%s=== Remoção de Máquina ===%s\n\n", STYLE_HEADER, COLOR_RESET);

    // Loop de seleção da máquina
    do {
        printf("%sDigite o ID da máquina que deseja remover, ou 'C' para cancelar:%s ",
               STYLE_INFO, COLOR_RESET);

        char input[10];
        scanf("%s", input);

        if (input[0] == 'C' || input[0] == 'c') {
            printf("\n%sProcesso de remoção cancelado pelo usuário.%s\n",
                   STYLE_WARNING, COLOR_RESET);
            return;
        }

        if (sscanf(input, "%d", &machine_id) != 1) {
            printf("%sOpção inválida. Por favor, digite um número válido ou 'C' para cancelar.%s\n",
                   STYLE_ERROR, COLOR_RESET);
        } else {
            machine_index = findMachineById(machine_id);
            if (machine_index == -1) {
                printf("%sMáquina com ID %d não encontrada. Por favor, tente novamente.%s\n",
                       STYLE_ERROR, machine_id, COLOR_RESET);
            } else {
                break;
            }
        }
    } while (machine_index == -1);

    // Processo de confirmação
    if (machine_index != -1) {
        // Exibir detalhes da máquina selecionada
        printf("\n%s=== Confirmação de Remoção ===%s\n\n", STYLE_HEADER, COLOR_RESET);
        printf("%sMáquina Selecionada:%s\n", STYLE_INFO, COLOR_RESET);
        printf("  %s•%s ID: %s%d%s\n", STYLE_SUCCESS, COLOR_RESET,
               STYLE_HIGHLIGHT, machines[machine_index].id, COLOR_RESET);
        printf("  %s•%s Nome: %s%s%s\n", STYLE_SUCCESS, COLOR_RESET,
               STYLE_HIGHLIGHT, machines[machine_index].name, COLOR_RESET);
        printf("  %s•%s Status: ", STYLE_SUCCESS, COLOR_RESET);

        // Exibir status com a cor apropriada
        const char* status_color;
        const char* status_text;
        if (strcmp(machines[machine_index].state, "ON") == 0) {
            status_color = COLOR_YELLOW;
            status_text = "Pronta para Operar";
        } else if (strcmp(machines[machine_index].state, "OFF") == 0) {
            status_color = COLOR_RED;
            status_text = "Desligada";
        } else if (strcmp(machines[machine_index].state, "OP") == 0) {
            status_color = COLOR_GREEN;
            status_text = "Em Operação";
        } else {
            status_color = COLOR_WHITE;
            status_text = "Estado Desconhecido";
        }
        printf("%s%s%s\n\n", status_color, status_text, COLOR_RESET);

        // Verificar se a máquina pode ser removida
        if (!canRemoveMachine(&machines[machine_index])) {
            return; // Se não puder ser removida, sai da função
        }

        printf("%sDeseja remover esta máquina? (S para sim, C para cancelar):%s ",
               STYLE_WARNING, COLOR_RESET);
        while (getchar() != '\n');  // Limpar o buffer de entrada
        scanf("%c", &cancel_choice);

        if (cancel_choice == 'C' || cancel_choice == 'c') {
            printf("\n%sProcesso de remoção cancelado pelo usuário.%s\n",
                   STYLE_WARNING, COLOR_RESET);
            return;
        }

        // Remover a máquina
        for (int i = machine_index; i < machine_count - 1; i++) {
            machines[i] = machines[i + 1];
        }
        machine_count--;

        // Mensagem de sucesso com separador visual
        printf("\n%s═══════════════════════════════════════%s\n", STYLE_SUCCESS, COLOR_RESET);
        printf("%sMáquina removida com sucesso!%s\n", STYLE_SUCCESS, COLOR_RESET);
        printf("%s• ID: %d%s\n", STYLE_SUCCESS, machine_id, COLOR_RESET);
        printf("%s═══════════════════════════════════════%s\n", STYLE_SUCCESS, COLOR_RESET);
    }
}

// Função para verificar o status das máquinas
void checkMachineStatus() {
    printf("\n");
    if (machine_count == 0) {
        printf("%sNenhuma máquina disponível no momento.%s\n", STYLE_WARNING, COLOR_RESET);
        return;
    }

    showAvailableMachines();
    printf("\n");

    int machine_id;
    while (1) {
        printf("%sDigite o ID da máquina para ver mais detalhes ou 'C' para cancelar:%s ",
               STYLE_INFO, COLOR_RESET);
        char input[10];
        scanf("%s", input);

        if (input[0] == 'C' || input[0] == 'c') {
            printf("%sProcesso de visualização cancelado.%s\n", STYLE_WARNING, COLOR_RESET);
            return;
        }

        if (sscanf(input, "%d", &machine_id) != 1) {
            printf("%sOpção inválida. Se deseja cancelar, digite 'C'.%s\n",
                   STYLE_ERROR, COLOR_RESET);
        } else {
            int machine_index = findMachineById(machine_id);
            if (machine_index == -1) {
                printf("%sMáquina com ID %d não encontrada. Tente novamente.%s\n",
                       STYLE_ERROR, machine_id, COLOR_RESET);
            } else {
                displayMachineDetails(&machines[machine_index]);
                return;
            }
        }
    }
}
// Função para exportar as operações das máquinas
void exportMachineOperations() {
	printf("\n");
    if (machine_count == 0) {
        printf(STYLE_INFO "Não há máquinas para exportar.\n" COLOR_RESET);
        return;
    }

    // Exibir todas as máquinas disponíveis
    showAvailableMachines(machines, machine_count);
    printf("\n");

    int machine_id;

    // Solicitar o ID da máquina cujas operações deseja exportar ou permitir o cancelamento
    printf(STYLE_INFO "Digite o ID da máquina cujas operações deseja exportar (ou 'C' para cancelar): " COLOR_RESET);
    char input[10];  // Array para armazenar a entrada do usuário
    scanf("%s", input);  // Lê a entrada como string

    // Se o usuário digitar 'C' ou 'c', cancela o processo
    if (input[0] == 'C' || input[0] == 'c') {
        printf(STYLE_ERROR "Processo de exportação cancelado.\n" COLOR_RESET);
        return;  // Cancelamento do processo
    }

    // Verificar se o ID da máquina é válido
    if (sscanf(input, "%d", &machine_id) != 1) {
        printf(STYLE_WARNING"ID inválido. Processo de exportação cancelado.\n"COLOR_RESET);
        return;
    }

    // Verificar se a máquina existe
    int machine_index = -1;
    for (int i = 0; i < machine_count; i++) {
        if (machines[i].id == machine_id) {
            machine_index = i;
            break;
        }
    }

    if (machine_index == -1) {
        printf(STYLE_WARNING"Máquina com ID %d não encontrada.\n"COLOR_RESET, machine_id);
        return;
    }

    // Obter a máquina selecionada
    Machine *m = &machines[machine_index];

    // Gerar o nome do arquivo com o nome da máquina
    char filename[MAX_NAME_LEN + 20];  // Espaço extra para '_operations.csv'
    snprintf(filename, sizeof(filename), "%s_operations.csv", m->name);

    // Abrir o arquivo CSV para escrita
    FILE *file = fopen(filename, "w");
    if (file == NULL) {
        printf(STYLE_ERROR"Erro ao abrir o arquivo para exportação.\n"COLOR_RESET);
        return;
    }

    // Escrever o cabeçalho no arquivo CSV
    fprintf(file, "Máquina ID;Máquina Nome;Operação ID;Operação Nome\n");

	// Verificar se existem operações atribuídas e exportá-las
    int operation_found = 0;
    for (int i = 0; i < m->operation_count; i++) {  // Iterando sobre todas as operações atribuídas
        int operation_index = findOperationById(m->operation_ids[i]);
        if (operation_index != -1) {
            // Escrever os dados da operação no formato CSV
            fprintf(file, "%d;%s;%d;%s\n", m->id, m->name, m->operation_ids[i], operations[operation_index].name);
            operation_found = 1;
        }
    }

    // Caso não haja operações, informar no arquivo
    if (!operation_found) {
        fprintf(file, "Nenhuma operação atribuída.\n");
    }

    fclose(file);  // Fecha o arquivo após a escrita
    printf("Operações exportadas com sucesso para '%s'.\n", filename);
}

void showMachineMenu(Machine* machine) {
    printf("\n%s=== Controle da Máquina ===%s\n", STYLE_HEADER, COLOR_RESET);
    printf("%sID: %d - Nome: %s%s\n",
           STYLE_INFO, machine->id, machine->name, COLOR_RESET);

    printf("\n%sComandos disponíveis:%s\n", STYLE_WARNING, COLOR_RESET);
    printf("• %sON,<número>%s - Liga a máquina com uma operação\n", STYLE_SUCCESS, COLOR_RESET);
    printf("• %sOP,<número>%s - Define uma operação\n", STYLE_SUCCESS, COLOR_RESET);
    printf("• %sOFF%s       - Desliga a máquina\n", STYLE_ERROR, COLOR_RESET);
    printf("• %sC%s         - Cancela e retorna ao menu principal\n", STYLE_WARNING, COLOR_RESET);
}


void controlMachine(int fd, Machine* machine) {
    while (1) {
        showMachineMenu(machine);

        char op[10] = {0};
        int n = -1;
        char cmd[20] = {0};
        char input[20] = {0};

        // Lê a entrada do usuário
        printf("%sDigite um comando (ou 'C' para cancelar): %s", STYLE_INFO, COLOR_RESET);
        scanf("%19s", input);

        // Remove o caractere de nova linha e substitui vírgulas por espaços
        input[strcspn(input, "\n")] = '\0';
        for (size_t i = 0; i < strlen(input); i++) {
            if (input[i] == ',') {
                input[i] = ' ';
            }
        }

        clearInputBuffer();

        // Verifica se o usuário quer cancelar
        if (toupper(input[0]) == 'C') {
            printf("%sRetornando ao menu de seleção de máquinas...%s\n",
                   STYLE_INFO, COLOR_RESET);
            return;
        }

        // Processa os comandos ON/OP com número
        if (sscanf(input, "%s %d", op, &n) == 2) {
            if ((strcasecmp(op, "ON") == 0 || strcasecmp(op, "OP") == 0) &&
                n >= 0 && n <= 31) {

                if (processCommand(op, n, cmd)) {
                    printf("%sComando formatado: %s%s\n",
                           STYLE_INFO, cmd, COLOR_RESET);

                    sendCommandToMachine(fd, cmd);
                    strcpy(machine->state, op);

                    // Verifica se a operação já existe
                    int found = 0;
                    for (int i = 0; i < machine->operation_count; i++) {
                        if (machine->operation_ids[i] == n) {
                            found = 1;
                            break;
                        }
                    }

                    // Adiciona nova operação se não existir
                    if (!found && machine->operation_count < MAX_OPERATIONS) {
                        machine->operation_ids[machine->operation_count++] = n;
                        printf("%sOperação %d (%s) atribuída à máquina %s.%s\n",
                               STYLE_SUCCESS, operations[n].id,
                               operations[n].name, machine->name, COLOR_RESET);
                    } else {
                        if (found) {
                            printf("%sOperação %d (%s) já atribuída à máquina %s.%s\n",
                                   STYLE_INFO, operations[n].id,
                                   operations[n].name, machine->name, COLOR_RESET);
                        } else {
                            printf("%sCapacidade máxima de operações atingida para a máquina %s.%s\n",
                                   STYLE_WARNING, machine->name, COLOR_RESET);
                        }
                    }

                    time(&machine->timestamp);
                    readSensorData(fd, machine);
                } else {
                    printf("%sComando inválido. Tente novamente.%s\n",
                           STYLE_WARNING, COLOR_RESET);
                }
            } else {
                printf("%sComando inválido ou número da operação fora do intervalo (0-31).%s\n",
                       STYLE_WARNING, COLOR_RESET);
            }
        }
        // Processa o comando OFF
        else if (sscanf(input, "%s", op) == 1) {
            if (strcasecmp(op, "OFF") == 0) {
                strcpy(cmd, "OFF");
                printf("%sComando formatado: %s%s\n",
                       STYLE_INFO, cmd, COLOR_RESET);

                sendCommandToMachine(fd, cmd);
                strcpy(machine->state, "OFF");
                printf("%sMáquina desligada com sucesso.%s\n",
                       STYLE_SUCCESS, COLOR_RESET);
            } else {
                printf("%sComando inválido. Tente novamente.%s\n",
                       STYLE_WARNING, COLOR_RESET);
            }
        } else {
            printf("%sEntrada inválida. Tente novamente.%s\n",
                   STYLE_WARNING, COLOR_RESET);
        }
    }
}

void controlMachines(int fd) {

	clearInputBuffer();

    while (1) {
        printf("\n");
        if (machine_count == 0) {
            printf(STYLE_INFO "Não há máquinas registradas.\n" COLOR_RESET);
            return;
        }

        showAvailableMachines();

        printf(STYLE_INFO "\nDigite o ID da máquina que deseja controlar ( 'C' para cancelar): " COLOR_RESET);

        char input[10];  // Array para armazenar a entrada do usuário
        if (fgets(input, sizeof(input), stdin) == NULL) {  // Lê a entrada como string
            printf(STYLE_WARNING "Erro ao ler entrada. Tente novamente.\n" COLOR_RESET);
            continue;
        }

        // Remove o caractere de nova linha, se presente
        input[strcspn(input, "\n")] = '\0';

        // Verifica se o usuário quer cancelar
        if (strcasecmp(input, "C") == 0) {
            printf(STYLE_WARNING "Retornando ao menu principal...\n" COLOR_RESET);
            return;  // Cancelamento do processo
        }

        // Tenta converter a entrada para um número
        int selectedId;
        if (sscanf(input, "%d", &selectedId) == 1) {
            Machine* selectedMachine = selectMachine(selectedId);
            if (selectedMachine == NULL) {
                printf(STYLE_WARNING "ID da máquina inválido. Tente novamente.\n" COLOR_RESET);
            } else {
                printf(STYLE_INFO "Você selecionou a máquina com ID: %d\n" COLOR_RESET, selectedMachine->id);
                controlMachine(fd, selectedMachine);
            }
        } else {
            printf(STYLE_ERROR "Entrada inválida. Tente novamente.\n" COLOR_RESET);
        }
    }
}

void processCommandForMachine(Machine* machine, const char* command, int fd) {
    char op[10];
    int n = -1;  // Inicializa n como -1 caso não haja número

    // Extrair o formato "<op>,<número>" ou "<on>"
    if (sscanf(command, "%[^,],%d", op, &n) == 2) {
        char cmd[20];
        if (processCommand(op, n, cmd)) {

            printf("Comando enviado: %s,%d\n", op, n);
            printf("Comando formatado: %s\n", cmd);
            sendCommandToMachine(fd, cmd);
            strcpy(machine->state, op);

            // Adiciona a operação à lista de operações da máquina, se não estiver presente
            int found = 0;
            for (int i = 0; i < machine->operation_count; i++) {
				if (machine->operation_ids[i] == n) {
					found = 1;
                    break;
                }
			}

			// Se a operação não foi encontrada, adicione-a
			if (!found && machine->operation_count < MAX_OPERATIONS) {
				machine->operation_ids[machine->operation_count++] = n;
				printf(STYLE_SUCCESS "Operação %d (%s) atribuída à máquina %s.\n" COLOR_RESET, operations[n].id, operations[n].name, machine->name);
			} else {
				if (found) {
					printf(STYLE_INFO "Operação %d (%s) já atribuída à máquina %s.\n" COLOR_RESET, operations[n].id, operations[n].name, machine->name);
				} else {
					printf(STYLE_WARNING "Capacidade máxima de operações atingida para a máquina %s.\n" COLOR_RESET, machine->name);
				}
			}

            time(&machine->timestamp);

            readSensorData(fd, machine);

        } else {
            printf(STYLE_WARNING "Comando inválido. Tente novamente.\n" COLOR_RESET);
        }
    } else if (sscanf(command, "%s", op) == 1) {
        // Caso "OFF" sem número
        if (strcmp(op, "OFF") == 0) {
            char cmd[20] = "OFF";
            strcpy(cmd, "OFF");
            printf("Comando enviado: %s\n", cmd);
            sendCommandToMachine(fd, cmd);
            strcpy(machine->state, "OFF");
            printf("Máquina desligada.\n");
        } else {
            printf(STYLE_WARNING "Comando inválido. Tente novamente.\n" COLOR_RESET);
        }
    } else {
        printf(STYLE_WARNING "Entrada inválida. Tente novamente.\n" COLOR_RESET);
    }

    // Aguardar 2 segundos para visualização
    sleep(2);
}

void instructMachines(int fd) {
    printf("\n");
    if (machine_count == 0) {
        printf(STYLE_INFO "Não há máquinas registadas.\n" COLOR_RESET);
        return;
    }

    char filename[100];
    printf(STYLE_INFO "Digite o nome do arquivo de configuração para carregar ou 'C' para cancelar: " COLOR_RESET);
    scanf("%99s", filename);  // Limita a entrada a 99 caracteres
    clearInputBuffer();       // Limpa o buffer após a leitura

    // Verifica se o usuário digitou 'C' ou 'c'
    if (strcasecmp(filename, "C") == 0) {
        printf("Carregamento do arquivo cancelado.\n");
        return; // Sai da função
    }

    FILE *file = fopen(filename, "r");
    if (file == NULL) {
        printf("Erro ao abrir o arquivo %s. Verifique se o arquivo existe.\n", filename);
        return;
    }

    char line[256];
    while (fgets(line, sizeof(line), file)) {
        // Remover o caractere de nova linha
        line[strcspn(line, "\n")] = '\0';

        // Separar o ID da máquina (antes do primeiro ';')
        char* machine_id_str = strtok(line, ";");
        if (machine_id_str == NULL) {
            printf("Linha inválida: %s\n", line);
            continue;
        }

        int machine_id = atoi(machine_id_str);
        int machine_index = findMachineById(machine_id);
        if (machine_index == -1) {
            printf("\nMáquina com ID %d não registada.\n", machine_id);
            continue;
        }

        // Apenas se encontrar a máquina
        printf("\nInstruções para a Máquina com ID %d.", machine_id);

        Machine* machine = &machines[machine_index];

        // Processar blocos de comandos: ON,ws13 ; OP,ws44 ; OFF
        char* remaining_commands = strtok(NULL, ""); // Pega o resto da linha
        if (remaining_commands == NULL) {
            printf("Sem comandos para a máquina %d.\n", machine_id);
            continue;
        }

        int instruction_count = 0; // Contador para instruções
        char* command_block = strtok(remaining_commands, ";");

        // Loop para processar comandos com contagem
        while (command_block != NULL) {
            char processed_command[256];
            char *source = command_block;
            char *dest = processed_command;

            // Remove "ws" dos comandos
            while (*source) {
                if (strncmp(source, "ws", 2) == 0) {
                    source += 2; // Pula "ws"
                } else {
                    *dest++ = *source++; // Copia o caractere
                }
            }
            *dest = '\0'; // Adiciona o terminador nulo

            printf("\nInstrução %d: %s\n", ++instruction_count, processed_command);

            processCommandForMachine(machine, processed_command, fd);

            // Próximo bloco de comandos
            command_block = strtok(NULL, ";");
        }
    }

    fclose(file);
}


void allocateMachines() {
    // Alocar memória para o array de máquinas com a capacidade inicial
    machines = (Machine *)malloc(machine_capacity * sizeof(Machine));
    if (machines == NULL) {
        printf("Erro ao alocar memória para as máquinas.\n");
        exit(1); // Termina o programa em caso de falha de alocação
    }
}

void freeMachines() {
    free(machines);
}
