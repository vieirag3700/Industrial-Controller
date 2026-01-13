.section .text
.global get_n_element

get_n_element:
    # Registers:
    # %rsi = length
    # %rdx = address of tail
    # %rcx = address of head

    # Load tail and head into registers
    movl (%rdx), %r8d  # tail -> %r8d
    movl (%rcx), %r9d  # head -> %r9d

    # Case: Buffer empty (tail == head)
    cmpl %r8d, %r9d    # Compare tail and head
    je buffer_empty     # If equal, jump to empty case

    # Case: Tail > Head (wrap-around in circular buffer)
    cmpl %r9d, %r8d    # Compare tail and head
    jg wrap_around      # If tail > head, jump to wrap-around case

    # Case: Normal (head > tail)
    movl %r9d, %eax     # %eax = head
    subl %r8d, %eax     # %eax = head - tail
    jmp end

wrap_around:
    movl %esi, %eax     # %eax = length
    subl %r8d, %eax     # %eax = length - tail
    addl %r9d, %eax     # %eax = (length - tail) + head
    jmp end

buffer_empty:
    xorl %eax, %eax     # %eax = 0
    jmp end

end:
    ret
