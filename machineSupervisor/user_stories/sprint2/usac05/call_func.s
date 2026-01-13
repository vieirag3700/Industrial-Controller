.section .text
.global enqueue_value

enqueue_value:
    # Salva registradores usados no início
    pushq %rbx
    pushq %r10
    pushq %r11
    pushq %r12

    # Carrega os valores de head e tail
    movl (%rdx), %r10d       # tail em r10
    movl (%rcx), %r11d       # head em r11

    # Verifica se o buffer está cheio: (tail == (head + 1) % length)
    movl %r11d, %r12d        # r12 = head
    incl %r12d               # r12 = head + 1
    cmpl %esi, %r12d         # r12 >= length?
    jb no_wrap_check
    movl $0, %r12d           # r12 = 0 (head + 1 com wrap-around)
no_wrap_check:
    cmpl %r12d, %r10d        # tail == r12 (head + 1)?
    jne not_full

    # Se buffer está cheio, move o tail para frente
    incl %r10d
    cmpl %esi, %r10d         # tail >= length?
    jb no_wrap_tail
    movl $0, %r10d           # tail = 0
no_wrap_tail:
    movl %r10d, (%rdx)       # Atualiza tail

not_full:

    # Insere o valor no buffer
    movl (%rcx), %r11d       # head em r11
    movl %r8d, (%rdi, %r11, 4)  # buffer[head] = value

    # Incrementa o head
    incl %r11d
    cmpl %esi, %r11d         # head >= length?
    jb no_wrap_head
    movl $0, %r11d           # head = 0
no_wrap_head:
    movl %r11d, (%rcx)       # Atualiza head

    # Verifica se buffer está cheio após a inserção
    movl (%rdx), %r10d       # tail em r10
    movl (%rcx), %r11d       # head em r11
    movl %r11d, %r12d        # r12 = head
    incl %r12d               # r12 = head + 1
    cmpl %esi, %r12d         # r12 >= length?
    jb no_wrap_final_check
    movl $0, %r12d           # r12 = 0 (head + 1 com wrap-around)
no_wrap_final_check:
    cmpl %r12d, %r10d        # tail == r12 (head + 1)?
    jne buffer_not_full

    movl $1, %eax            # Retorna 1 (buffer cheio)
    jmp cleanup

buffer_not_full:
    movl $0, %eax            # Retorna 0 (buffer não está cheio)

cleanup:
    # Restaura os registradores
    popq %r12
    popq %r11
    popq %r10
    popq %rbx
    ret

