.section .text
.global format_command
.extern get_number_binary

format_command:
    # Preserva registradores
    pushq %rbx
    pushq %rdi
    pushq %rsi
    pushq %rdx
    pushq %rcx
    pushq %r8
    pushq %r9

    movl %esi, %eax             # Número fornecido no argumento n

    # Validar número dentro do intervalo [0,31]
    cmpl $31, %esi              # Se valor > 31, retorna falha
    jg end_failure
    cmpl $0, %esi               # Se valor < 0, retorna falha
    jl end_failure

    # Limpar buffer de comando (cmd)
    movq %rdx, %r8              # Salvar endereço original de cmd
    movl $20, %ecx              # Tamanho máximo do buffer
clean_cmd:
    cmpq $0, %rcx              # Alterado de %ecx para %rcx para corresponder ao sufixo `q`
    je check_str_start
    movb $0, (%rdx)
    incq %rdx
    decq %rcx                  # Alterado de decl para decq para manter a consistência de 64 bits
    jmp clean_cmd

check_str_start:
    movq %r8, %rdx              # Restaurar endereço do buffer
    cmpb $'o', (%rdi)           # Verifica 'o' ou 'O'
    je check_op
    cmpb $'O', (%rdi)
    je check_op
    jmp end_failure

check_op:
    incq %rdi
    cmpb $'p', (%rdi)           # Verifica 'p' ou 'P' (OP)
    je end_check_op
    cmpb $'P', (%rdi)
    je end_check_op
    cmpb $'n', (%rdi)           # Verifica 'n' ou 'N' (ON)
    je end_check_on
    cmpb $'N', (%rdi)
    je end_check_on
    cmpb $'f', (%rdi)           # Verifica 'f' ou 'F' (OFF)
    je check_off
    cmpb $'F', (%rdi)
    je check_off
    jmp end_failure

check_off:
    incq %rdi
    cmpb $'f', (%rdi)
    je end_check_off
    cmpb $'F', (%rdi)
    je end_check_off
    jmp end_failure

end_check_op:
    incq %rdi
    cmpb $0, (%rdi)
    jne end_failure
    movb $'O', (%rdx)
    incq %rdx
    movb $'P', (%rdx)
    incq %rdx
    movb $',', (%rdx)          # Adiciona vírgula após "OP"
    incq %rdx
    jmp convert_number

end_check_on:
    incq %rdi
    cmpb $0, (%rdi)
    jne end_failure
    movb $'O', (%rdx)
    incq %rdx
    movb $'N', (%rdx)
    incq %rdx
    movb $',', (%rdx)          # Adiciona vírgula após "ON"
    incq %rdx
    jmp convert_number

end_check_off:
    incq %rdi
    cmpb $0, (%rdi)
    jne end_failure
    movb $'O', (%rdx)
    incq %rdx
    movb $'F', (%rdx)
    incq %rdx
    movb $'F', (%rdx)
    incq %rdx
    movb $',', (%rdx)          # Adiciona vírgula após "OFF"
    incq %rdx
    jmp convert_number

# Converte número para binário
convert_number:
    movl %esi, %edi             # Número para conversão (n -> edi)
    movq %rdx, %rsi             # Ponteiro do buffer `bits`

    subq $8, %rsp               # Alinhar pilha
    call get_number_binary      # Chamar a função `get_number_binary`
    addq $8, %rsp               # Restaurar alinhamento

    testl %eax, %eax            # Verificar sucesso da conversão
    je end_failure

    # Agora, adicionar o número binário ao buffer
    # (Nota: A função get_number_binary já coloca os bits no buffer, então apenas continuamos com o formato)
    movl $1, %eax               # Sucesso
    jmp end_success

end_failure:
    movl $0, %eax               # Falha

end_success:
    # Restaurar registradores
    popq %r9
    popq %r8
    popq %rcx
    popq %rdx
    popq %rsi
    popq %rdi
    popq %rbx
    ret

.section .note.GNU-stack,"",@progbits
