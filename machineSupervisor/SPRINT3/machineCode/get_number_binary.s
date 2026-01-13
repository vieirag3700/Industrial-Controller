.section .text
.global get_number_binary

get_number_binary:
    # Verifica se o ponteiro `bits` é NULL
    test %rsi, %rsi        # Se bits == NULL
    jz .error_return       # Retorna erro

    # Verifica se `n` está fora do intervalo [0, 31]
    cmpl $0, %edi          # Se n < 0
    jl .error_return       # Retorna erro
    cmpl $31, %edi         # Se n > 31
    jg .error_return       # Retorna erro

    # Inicializa o índice (para armazenar no array)
    xor %rbx, %rbx         # rbx = índice do array `bits`

.loop:
    # Extrai o bit menos significativo
    mov %rdi, %rax         # Copia `n` para rax
    and $1, %rax           # Isola o LSB de `n`
    add $'0', %al          # Converte 0 ou 1 para caractere ASCII ('0' ou '1')
    mov %al, (%rsi, %rbx)  # Armazena o caractere no array `bits`

    # Incrementa o índice e adiciona vírgula, se necessário
    inc %rbx               # Incrementa o índice
    cmp $5, %rbx           # Verifica se processou os 5 bits
    jge .done              # Se sim, sai do loop

    movb $',', (%rsi, %rbx) # Adiciona vírgula após o bit
    inc %rbx               # Incrementa o índice para o próximo caractere

    # Desloca `n` 1 bit para a direita
    shr $1, %rdi           # Remove o LSB de `n`
    jmp .loop              # Continua para o próximo bit

.done:
    # Adiciona caractere nulo ('\0') no final
    movb $0, (%rsi, %rbx)

    # Retorna 1 (sucesso)
    mov $1, %eax
    ret

.error_return:
    # Retorna 0 em caso de erro
    mov $0, %eax
    ret
.section .note.GNU-stack,"",@progbits
