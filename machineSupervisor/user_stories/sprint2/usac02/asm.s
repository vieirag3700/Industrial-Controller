.section .note.GNU-stack,"",@progbits
.global get_number_binary
.text

get_number_binary:
    # Parâmetros de entrada:
    # rdi -> n (valor inteiro de entrada, que será convertido para binário)
    # rsi -> bits (ponteiro para o array onde os bits binários serão armazenados)

    # Verificação de entrada inválida (ponteiro bits == NULL)
    test %rsi, %rsi       # Verifica se o ponteiro `bits` é NULL (se não foi passado um endereço válido)
    jz .error_return      # Se `bits` for NULL, pula para a parte de erro e retorna 0

    # Verificação de entrada inválida (n < 0 ou n >= 32)
    cmp $0, %rdi          # Verifica se o valor de `n` (em rdi) é negativo
    jl .error_return      # Se `n` for negativo, pula para a parte de erro e retorna 0
    cmp $32, %rdi         # Verifica se `n` é maior ou igual a 32 (valor fora do intervalo esperado para 5 bits)
    jge .error_return     # Se `n` for maior ou igual a 32, pula para a parte de erro e retorna 0

    # Salva os registradores do chamador para preservar o estado
    push %rdi             # Salva o valor de `n` (rdi) na pilha
    push %rbx             # Salva o valor de `rbx` (índice para o array) na pilha

    # Inicializa o índice (rbx) como 0
    xor %rbx, %rbx        # Limpa o valor de `rbx` (onde será armazenado o índice do array `bits`), iniciando em 0

    # Loop para extrair os 5 bits de `n`
.loop:
    # Verifica se já processamos 5 bits
    cmp $5, %rbx          # Compara o valor do índice `rbx` com 5 (número de bits que vamos extrair)
    jge .end_loop         # Se já processamos 5 bits, sai do loop e vai para a parte final

    # Extrai o bit menos significativo de `n`
    mov %rdi, %rax        # Copia o valor de `n` para o registrador `rax`
    and $1, %rax          # Aplica uma máscara para extrair apenas o bit menos significativo de `n`
    movzx %al, %rax       # Converte o bit extraído (que pode ser 0 ou 1) para um valor de 0 ou 1 em `rax`

    # Armazena o LSB no array `bits[rbx]`
    mov %al, (%rsi, %rbx) # Armazena o valor do bit extraído (0 ou 1) no array `bits`, no índice `rbx`

    # Desloca `n` 1 bit para a direita
    shr $1, %rdi          # Desloca o valor de `n` (em rdi) 1 bit para a direita, para processar o próximo bit

    # Incrementa o índice (rbx)
    inc %rbx              # Incrementa o índice `rbx`, para o próximo índice do array `bits`
    jmp .loop             # Retorna ao início do loop para processar o próximo bit

.end_loop:
    # Finaliza a execução do loop
    # Restaura os registradores do chamador
    pop %rbx              # Restaura o valor de `rbx` da stack
    pop %rdi              # Restaura o valor original de `rdi` (o valor de `n` que foi armazenado na stack)

    # Retorna 1, indicando que a operação foi bem-sucedida
    mov $1, %eax          # Define o valor de return como 1 (indicando sucesso)
    ret                   # Retorna da função

.error_return:
    # Retorna 0 em caso de erro (entrada inválida)
    mov $0, %eax          # Define o valor de return como 0 (indicando erro)
    ret                   # Retorna da função com erro
