.text
.global extract_data

extract_data:
    # estado atual dos Register
    pushq %rbp
    movq %rsp, %rbp
    pushq %r10           # Register para valor
    pushq %r11           # Register para string
    pushq %r12           # Register para token
    pushq %r13           # Register para unidade

    # Verificar se algum parâmetro está nulo
    testq %rdi, %rdi        # Verificar se a string (str) está nula
    je return_zero          # Se nula, retornar 0
    testq %rsi, %rsi        # Verificar se o token está nulo
    je return_zero          # Se nulo, retornar 0
    testq %rdx, %rdx        # Verificar se a unidade está nula
    je return_zero          # Se nula, retornar 0
    testq %rcx, %rcx        # Verificar se o valor está nulo
    je return_zero          # Se nulo, retornar 0

    # Inicializar os ponteiros
    movq %rdi, %r11         # Armazenar o ponteiro da string em %r11
    movq %rsi, %r12         # Armazenar o ponteiro do token em %r12
    movq %rdx, %r13         # Armazenar o ponteiro da unidade em %r13
    movq %rcx, %r10         # Armazenar o ponteiro do valor em %r10

    movl $0, (%r10)         # Inicializar o valor (*value = 0)
    movb $0, (%r13)         # Inicializar a unidade (*unit = '\0')

    # Verificar se as strings não estão vazias
    cmpb $0, (%r11)         # A string (str) está vazia?
    je return_zero          # Se vazia, retornar 0
    cmpb $0, (%r12)         # O token está vazio?
    je return_zero          # Se vazio, retornar 0

search_loop:
    # Iniciar a busca com os ponteiros atuais
    movq %r11, %rdi         # Ponteiro da string
    movq %r12, %rsi         # Ponteiro do token

compare_chars:
    # Comparar o token com a string
    movb (%rsi), %al        # Carregar o próximo caractere do token
    testb %al, %al          # Verificar se é o fim do token
    jz token_found          # Se for o fim, verificar correspondência

    movb (%rdi), %cl        # Carregar o próximo caractere da string
    testb %cl, %cl          # Verificar se é o fim da string
    jz return_zero          # Se for o fim, retornar 0

    cmpb %al, %cl           # Comparar caracteres (token vs string)
    jne next_char           # Se não forem iguais, avançar para o próximo

    incq %rdi               # Avançar para o próximo caractere da string
    incq %rsi               # Avançar para o próximo caractere do token
    jmp compare_chars       # Continuar a comparar

token_found:
    # Verificar se o token é "HUM" ou "TEMP"
    movq %r12, %rsi         # Reiniciar ponteiro do token

    cmpb $'H', (%rsi)
    je check_hum            # Se começar com 'H', verificar "HUM"

    cmpb $'T', (%rsi)
    je check_temp           # Se começar com 'T', verificar "TEMP"
    jmp return_zero         # Se não for nenhum, retornar 0

check_hum:
    # Verificar se o token é "HUM"
    cmpb $'U', 1(%rsi)
    jne return_zero
    cmpb $'M', 2(%rsi)
    jne return_zero
    cmpb $0, 3(%rsi)        # Verificar o fim do token
    je token_matched
    jmp return_zero

check_temp:
    # Verificar se o token é "TEMP"
    cmpb $'E', 1(%rsi)
    jne return_zero
    cmpb $'M', 2(%rsi)
    jne return_zero
    cmpb $'P', 3(%rsi)
    jne return_zero
    cmpb $0, 4(%rsi)        # Verificar o fim do token
    je token_matched
    jmp return_zero

token_matched:
    # Verificar se o próximo caractere após o token é '&'
    cmpb $'&', (%rdi)
    jne next_char           # Se não for '&', avançar

    # Processar a unidade
    incq %rdi               # Saltar o '&'

    # Verificar o prefixo "unit:"
    cmpb $'u', (%rdi)
    jne return_zero
    cmpb $'n', 1(%rdi)
    jne return_zero
    cmpb $'i', 2(%rdi)
    jne return_zero
    cmpb $'t', 3(%rdi)
    jne return_zero
    cmpb $':', 4(%rdi)
    jne return_zero

    addq $5, %rdi           # Saltar "unit:"
    movq %r13, %rdx         # Preparar ponteiro para unidade

copy_unit:
    # Copiar os caracteres da unidade
    movb (%rdi), %al
    cmpb $'&', %al          # Verificar fim da unidade ('&')
    je process_value
    testb %al, %al          # Verificar fim da string
    jz return_zero

    movb %al, (%rdx)        # Copiar caractere
    incq %rdi               # Avançar no ponteiro da string
    incq %rdx               # Avançar no destino da unidade
    jmp copy_unit           # Continuar a copiar

process_value:
    # Terminar a unidade com '\0'
    movb $0, (%rdx)
    incq %rdi               # Saltar o '&'

    # Verificar o prefixo "value:"
    cmpb $'v', (%rdi)
    jne return_zero
    cmpb $'a', 1(%rdi)
    jne return_zero
    cmpb $'l', 2(%rdi)
    jne return_zero
    cmpb $'u', 3(%rdi)
    jne return_zero
    cmpb $'e', 4(%rdi)
    jne return_zero
    cmpb $':', 5(%rdi)
    jne return_zero

    addq $6, %rdi           # Saltar "value:"
    xorl %eax, %eax         # Inicializar o valor para 0

convert_digits:
    # Converter a parte numérica para um valor inteiro
    movb (%rdi), %cl
    testb %cl, %cl          # Verificar fim da string
    jz value_end
    cmpb $'#', %cl          # Verificar fim do número
    je value_end

    subb $'0', %cl          # Converter caractere para dígito
    cmpb $9, %cl            # Verificar se é um dígito válido
    ja return_zero

    imull $10, %eax         # Multiplicar acumulado por 10
    movzbl %cl, %ecx        # Adicionar o dígito atual
    addl %ecx, %eax

    incq %rdi               # Avançar para o próximo caractere
    jmp convert_digits

value_end:
    # Guardar o valor convertido
    movl %eax, (%r10)
    movl $1, %eax           # Retornar sucesso
    jmp finish

next_char:
    # Avançar para a próxima posição da string
    incq %r11
    jmp search_loop

return_zero:
    # Retornar 0 em caso de erro
    xorl %eax, %eax

finish:
    # Restaurar os registers
    popq %r13
    popq %r12
    popq %r11
    popq %r10
    movq %rbp, %rsp
    popq %rbp
    ret
.section .note.GNU-stack,"",@progbits
