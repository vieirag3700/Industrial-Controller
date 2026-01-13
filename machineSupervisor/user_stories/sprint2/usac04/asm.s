.section .text
    .global format_command
    .extern get_number_binary

format_command:

    # Preserva registradores
    push %rbx
    push %rdi
    push %rsi
    push %rdx
    push %rcx
    push %r8
    push %r9

    movl %esi, %eax          # Número fornecido no argumento n

    # Validar número dentro do intervalo [0,31]
    cmpl $31, %esi           # Se valor > 31, retorna falha
    jg end0
    cmpl $0, %esi            # Se valor < 0, retorna falha
    jl end0

    # Normalizar e validar string de comando
    movl $20, %ecx           # Tamanho máximo do cmd

    clean_cmd:
        cmpl $0, %ecx        # Preenche cmd com zeros
        je check_str0
        movb $0, (%rdx)
        addq $1, %rdx
        decl %ecx
        jmp clean_cmd

    check_str0:
        cmpb $'o', (%rdi)    # Verifica 'o' ou 'O'
        je check_str1
        cmpb $'O', (%rdi)
        je check_str1
        jmp end0

    check_str1:
        incq %rdi
        cmpb $'p', (%rdi)    # Verifica 'p' ou 'P' (OP)
        je end_checkOP
        cmpb $'P', (%rdi)
        je end_checkOP
        cmpb $'n', (%rdi)    # Verifica 'n' ou 'N' (ON)
        je end_checkON
        cmpb $'N', (%rdi)
        je end_checkON
        cmpb $'f', (%rdi)    # Verifica 'f' ou 'F' (OFF)
        je check_str2
        cmpb $'F', (%rdi)
        je check_str2
        jmp end0

    check_str2:
        incq %rdi
        cmpb $'f', (%rdi)
        je end_checkOFF
        cmpb $'F', (%rdi)
        je end_checkOFF
        jmp end0

    end_checkOP:
        incq %rdi
        cmpb $0, (%rdi)
        jne end0
        strOP:
            movb $'O', (%rdx)
            incq %rdx
            movb $'P', (%rdx)
            jmp convert

    end_checkON:
        incq %rdi
        cmpb $0, (%rdi)
        jne end0
        strON:
            movb $'O', (%rdx)
            incq %rdx
            movb $'N', (%rdx)
            jmp convert

    end_checkOFF:
        incq %rdi
        cmpb $0, (%rdi)
        jne end0
        strOFF:
            movb $'O', (%rdx)
            incq %rdx
            movb $'F', (%rdx)
            incq %rdx
            movb $'F', (%rdx)
            jmp convert

    # Converte número para binário
    convert:
        addq $10, %rdx        # Espaço para CMD + vírgulas
        movl %esi, %edi       # Número a ser convertido
        movq %rdx, %rsi       # Buffer de saída

        subq $8, %rsp         # Alinhar a pilha
        call get_number_binary
        addq $8, %rsp         # Desalinha a pilha

        cmpl $5, %ebx         # Checa número de bits
        je end1

        complete:
            movb $'0', (%rsi) # Preenche zeros
            decq %rsi
            movb $',', (%rsi)
            decq %rsi
            incl %ebx
            jmp complete

    end1:
        movl $1, %eax         # Sucesso

        # Restaura registradores
        pop %r9
        pop %r8
        pop %rcx
        pop %rdx
        pop %rsi
        pop %rdi
        pop %rbx

        ret

    end0:
        movl $0, %eax         # Falha

        # Restaura registradores
        pop %r9
        pop %r8
        pop %rcx
        pop %rdx
        pop %rsi
        pop %rdi
        pop %rbx

        ret
