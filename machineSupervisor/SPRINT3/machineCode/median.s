.section .text
.global median
median:
    pushq %rbp
    movq %rsp, %rbp

    testl %esi, %esi
    jle end_failure

    movl %esi, %ecx
    movq %rdi, %r8
    movq %rdx, %r9
    pushq %rsi
    pushq %rdi
    pushq %rdx

    movb $1, %dl
    call sort_array
    popq %rdx
    popq %rdi
    popq %rsi

    testl %eax, %eax
    jz end_failure

    xor %rax, %rax
    movl %esi, %eax
    shrl $1, %eax
    testl $1, %esi
    jnz odd

    movl (%rdi,%rax,4), %esi
    movl -4(%rdi,%rax,4), %r8d
    addl %r8d, %esi
    sarl $1, %esi
    movl %esi, (%rdx)
    jmp end_success

odd:
    movl (%rdi,%rax,4), %esi
    movl %esi, (%rdx)

end_success:
    movl $1, %eax

    movq %rbp, %rsp
    popq %rbp
        ret

end_failure:
    xorl %eax, %eax
    movl $-1, (%rdx)

    movq %rbp, %rsp
    popq %rbp
    ret
.section .note.GNU-stack,"",@progbits
