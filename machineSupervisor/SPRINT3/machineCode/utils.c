#include <ctype.h>
#include <stdlib.h>
#include "utils.h"

// Função para verificar se uma string é um número de ponto flutuante válido
int isFloatNumber(const char *str) {
    char *endptr;
    strtof(str, &endptr);
    // Verifica se o número foi totalmente convertido e se não há mais caracteres restantes
    return *endptr == '\0' && str != endptr;
}

// Função para verificar se uma string é um número inteiro válido
int isNumber(const char *str) {
    char *endptr;
    strtol(str, &endptr, 10);
    // Verifica se o número foi totalmente convertido e se não há mais caracteres restantes
    return *endptr == '\0' && str != endptr;
}
