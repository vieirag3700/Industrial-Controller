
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

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <ctype.h>
#include <unistd.h>
#include <sys/ioctl.h>
#include "operationManager.h"
#include "machManager.h"
#include "machineController.h"
#include "utils.h"


// Função para processar o ficheiro de configuração
void loadConfigFromFile() {
    printf("\n");
    char filename[100];

    printf("Digite o nome do arquivo de configuração para carregar as máquinas ou 'C' para cancelar: ");
    scanf("%99s", filename);
    clearInputBuffer();

    if (strcasecmp(filename, "C") == 0) {
        printf("%sCarregamento do arquivo cancelado.%s\n", STYLE_INFO, COLOR_RESET);
        return;
    }

    FILE *file = fopen(filename, "r");
    if (file == NULL) {
        printf("%sErro ao abrir o arquivo %s. Verifique se o arquivo existe.%s\n",
               STYLE_ERROR, filename, COLOR_RESET);
        return;
    }

    Machine temp_machine;
    char line[256];
    printf("\n");

    while (fgets(line, sizeof(line), file)) {
        if (line[0] == '\n') continue;

        char *token = strtok(line, ";");

        if (token != NULL) temp_machine.id = atoi(token);

        if (isMachineIdExist(temp_machine.id)) {
            printf("%sALERTA: Máquina com ID %d já existe. Máquina não foi registada.%s\n",
                   STYLE_WARNING, temp_machine.id, COLOR_RESET);
            continue;
        }

        if (temp_machine.id <= 0) {
            printf("%sALERTA: ID inválido (%d). O ID deve ser positivo.%s\n",
                   STYLE_WARNING, temp_machine.id, COLOR_RESET);
            continue;
        }

        token = strtok(NULL, ";");
        if (token != NULL) strncpy(temp_machine.name, token, MAX_NAME_LEN); // Nome

        token = strtok(NULL, ";");
        if (token != NULL) temp_machine.temp_min = atof(token); // Temperatura mínima

        token = strtok(NULL, ";");
        if (token != NULL) temp_machine.temp_max = atof(token); // Temperatura máxima

		// Verificação: temperatura máxima deve ser maior que a mínima
        if (temp_machine.temp_max <= temp_machine.temp_min) {
            printf("ALERTA: Temperatura máxima (%.2f) deve ser superior à mínima (%.2f) para a máquina ID %d.\n",
                   temp_machine.temp_max, temp_machine.temp_min, temp_machine.id);
            continue;
        }

        token = strtok(NULL, ";");
        if (token != NULL) temp_machine.hum_min = atof(token); // Humidade mínima

        token = strtok(NULL, ";");
        if (token != NULL) temp_machine.hum_max = atof(token); // Humidade máxima

		// Verificação: humidade máxima deve ser maior que a mínima
        if (temp_machine.hum_max <= temp_machine.hum_min) {
            printf("ALERTA: Humidade máxima (%.2f) deve ser superior à mínima (%.2f) para a máquina ID %d.\n",
                   temp_machine.hum_max, temp_machine.hum_min, temp_machine.id);
            continue;
        }

        // Verificação: humidade não pode ser negativa
        if  (temp_machine.hum_min < 0 || temp_machine.hum_max < 0)  {
			printf("ALERTA: Humidade mínima (%.2f) e máxima (%.2f) não podem ser negativas para a máquina ID %d.\n",
                   temp_machine.hum_min, temp_machine.hum_max, temp_machine.id);
            continue;
        }

        token = strtok(NULL, ";");
        if (token != NULL) temp_machine.circular_buffer_length = atoi(token); // Comprimento do buffer circular

        token = strtok(NULL, ";");
        if (token != NULL) temp_machine.median_window_length = atoi(token); // Comprimento da janela da mediana

		// Verificação: o comprimento da janela da mediana deve ser menor que o do buffer circular
        if (temp_machine.median_window_length >= temp_machine.circular_buffer_length) {
            printf("ALERTA: Comprimento da janela da mediana (%d) deve ser inferior ao comprimento do buffer circular (%d) para a máquina ID %d.\n",
                   temp_machine.median_window_length, temp_machine.circular_buffer_length, temp_machine.id);
            continue;
        }

		// Inicializa o status da máquina
        strncpy(temp_machine.state, "ON", sizeof(temp_machine.state) - 1); // Estado inicial "ON"
		temp_machine.state[sizeof(temp_machine.state) - 1] = '\0'; // Garantir terminação nula
        temp_machine.current_temp = temp_machine.temp_min; // Inicializa a temperatura como a mínima
        temp_machine.current_hum = temp_machine.hum_min;   // Inicializa a umidade como a mínima
        temp_machine.operation_count = 0;  // Inicializa o contador de operações

        // Inicializa todos os IDs de operações com -1 (nenhuma operação atribuída)
        for (int i = 0; i < MAX_OPERATIONS; i++) {
            temp_machine.operation_ids[i] = -1;
        }

        // Carrega as operações associadas, se houver (supondo que elas venham na linha após os dados da máquina)
        token = strtok(NULL, ";");
        while (token != NULL && temp_machine.operation_count < MAX_OPERATIONS) {
            int operation_id = atoi(token);
            if (operation_id != 0) {  // Ignora 0, pois significa que a operação não foi atribuída
                temp_machine.operation_ids[temp_machine.operation_count++] = operation_id;
            }
            token = strtok(NULL, ";"); // Próximo token (operações)
        }

        // Adiciona a máquina à lista de máquinas
        machines[machine_count] = temp_machine;
        machine_count++;

        // Confirmação da máquina carregada
        printf("%sMáquina carregada: ID: %d, Nome: %s, Temp: %.2f-%.2f°C, Hum: %.2f-%.2f%%,%s",
                      STYLE_SUCCESS, temp_machine.id, temp_machine.name, temp_machine.temp_min,
                      temp_machine.temp_max, temp_machine.hum_min, temp_machine.hum_max, COLOR_RESET);

               if (temp_machine.operation_count > 0) {
                   printf("%s Operações atribuídas: ", STYLE_INFO);
                   for (int j = 0; j < temp_machine.operation_count; j++) {
                       int operation_id = temp_machine.operation_ids[j];
                       int operation_index = findOperationById(operation_id);
                       if (operation_index != -1) {
                           printf("%d - %s", operation_id, operations[operation_index].name);
                           if (j < temp_machine.operation_count - 1) printf(", ");
                       }
                   }
                   printf("%s", COLOR_RESET);
               } else {
                   printf("%s Sem operações atribuídas%s", STYLE_WARNING, COLOR_RESET);
               }
               printf("\n");
    }

    fclose(file);
    printf("%sConfiguração carregada com sucesso.%s\n", STYLE_SUCCESS, COLOR_RESET);
}

void clearScreen() {
    #ifdef _WIN32
        system("cls"); // Comando para Windows
    #else
        system("clear"); // Comando para Unix/Linux
    #endif
}

// Função para obter a largura do terminal
int getTerminalWidth() {
    struct winsize w;
    ioctl(STDOUT_FILENO, TIOCGWINSZ, &w);
    return w.ws_col;
}

// Função para centralizar e exibir texto
void printCentered(const char* text) {
    int width = getTerminalWidth();
    int len = strlen(text);
    int pad = (width - len) / 2;
    for (int i = 0; i < pad; i++) {
        printf(" ");
    }
    printf("%s\n", text);
}

void showMenu() {
    printCentered(STYLE_HEADER "--- MENU PRINCIPAL ---" COLOR_RESET);
    printCentered(STYLE_INFO "Aplicação para KeepItSimple Solutions (KS)" COLOR_RESET);
    printf("\n");
    printCentered(STYLE_WARNING "Menu de Opções:" COLOR_RESET);
    printCentered(STYLE_SUCCESS "1." COLOR_RESET " Carregar configuração (USAC12)");
    printCentered(STYLE_SUCCESS "2." COLOR_RESET " Exportar operações de uma máquina (USAC13)");
    printCentered(STYLE_SUCCESS "3." COLOR_RESET " Adicionar máquina (USAC14)");
    printCentered(STYLE_SUCCESS "4." COLOR_RESET " Remover máquina (USAC14)");
    printCentered(STYLE_SUCCESS "5." COLOR_RESET " Verificar estado das máquinas (USAC14)");
    printCentered(STYLE_SUCCESS "6." COLOR_RESET " Atribuir operação a uma máquina (USAC15)");
    printCentered(STYLE_SUCCESS "7." COLOR_RESET " Controlar máquinas (USAC16/USAC18)");
    printCentered(STYLE_SUCCESS "8." COLOR_RESET " Instruir máquinas (USAC17/USAC18)");
    printCentered(STYLE_ERROR "9." COLOR_RESET " Sair");
}

int main() {
    const char *serialPort = "/dev/ttyACM0";
    int fd = configureSerialPort(serialPort);

    loadOperations("operations.txt");
    allocateMachines();

    int option = 0;

    do {
        showMenu();
        printf("%sEscolha uma opção: %s", STYLE_WARNING, COLOR_RESET);

        if (scanf("%d", &option) != 1) {
            while (getchar() != '\n');
            printf("%sEntrada inválida. Por favor, insira um número válido.%s\n",
                   STYLE_ERROR, COLOR_RESET);
            continue;
        }

        switch (option) {
            case 1:
                printf("%sA carregar configuração...%s\n", STYLE_INFO, COLOR_RESET);
                loadConfigFromFile();
                break;
            case 2:
                printf("%sA exportar operações de uma máquina...%s\n", STYLE_INFO, COLOR_RESET);
                exportMachineOperations();
                break;
            case 3:
                printf("%sA adicionar máquina...%s\n", STYLE_INFO, COLOR_RESET);
                addMachine();
                break;
            case 4:
                printf("%sA remover máquina...%s\n", STYLE_INFO, COLOR_RESET);
                removeMachine();
                break;
            case 5:
                printf("%sA verificar estado das máquinas...%s\n", STYLE_INFO, COLOR_RESET);
                checkMachineStatus();
                break;
            case 6:
                printf("%sA atribuir operação a uma máquina...%s\n", STYLE_INFO, COLOR_RESET);
                assignOperation();
                break;
            case 7:
                printf("%sA controlar máquinas...%s\n", STYLE_INFO, COLOR_RESET);
                controlMachines(fd);
                break;
            case 8:
                printf("%sA instruir máquinas...%s\n", STYLE_INFO, COLOR_RESET);
                instructMachines(fd);
                break;
            case 9:
                printf("%sA sair do programa...%s\n", STYLE_ERROR, COLOR_RESET);
                break;
            default:
                printf("%sOpção inválida. Tente novamente.%s\n", STYLE_ERROR, COLOR_RESET);
                break;
        }
    } while (option != 9);

    freeMachines();
    return 0;
}


