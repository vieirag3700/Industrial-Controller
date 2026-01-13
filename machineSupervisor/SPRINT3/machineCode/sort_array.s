.section .text
.global sort_array

sort_array:
    pushq %rbp
    movq %rsp, %rbp
    pushq %rbx
    pushq %r12
    pushq %r13
    pushq %r14
    pushq %r15

    subq $16, %rsp

    movl $0, %eax

    cmpl $0, %esi
    jle end0_sort

    movl $0, %ecx
    subl $1, %esi

    cmpb $1, %dl
    je ascending_sort_loop

    jmp descending_sort_loop

cont_ascending:
    movl $1000, %ebx

ascending_sort_loop:
    decl %ebx
    jz end_sort
    cmp %ecx, %esi
    je end_sort

    movl (%rdi, %rcx, 4), %r10d
    movl 4(%rdi, %rcx, 4), %r11d

    incl %ecx

    cmpl %r10d, %r11d
    jg ascending_sort_loop

    movl %r10d, (%rdi, %rcx, 4)
    movl %r11d, -4(%rdi, %rcx, 4)

    movl $0, %ecx
    jmp ascending_sort_loop

cont_descending:
    movl $1000, %edx

descending_sort_loop:
    decl %edx
    jz end_sort
    cmp %ecx, %esi
    je end_sort

    movl (%rdi, %rcx, 4), %r10d
    movl 4(%rdi, %rcx, 4), %r11d

    incl %ecx

    cmpl %r10d, %r11d
    jl descending_sort_loop

    movl %r10d, (%rdi, %rcx, 4)
    movl %r11d, -4(%rdi, %rcx, 4)

    movl $0, %ecx
    jmp descending_sort_loop

end_sort:
    movl $1, %eax

end0_sort:
    addq $16, %rsp
    popq %r15
    popq %r14
    popq %r13
    popq %r12
    popq %rbx
    popq %rbp

    ret
.section .note.GNU-stack,"",@progbits
