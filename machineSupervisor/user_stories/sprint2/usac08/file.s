.section .text
    .global move_n_to_array

move_n_to_array:
    # Save caller-saved registers
    pushq %r10
    pushq %r11
    pushq %r12
    pushq %r13
    pushq %r14

    # Inputs:
    # %rdi - buffer (int* buffer)
    # %rsi - length (int length)
    # %rdx - tail (int* tail)
    # %rcx - head (int* head)
    # %r8  - n (int n)
    # %r9  - array (int* array)

    # Load tail and head values
    movl (%rdx), %r10d       # Load *tail -> %r10d
    movl (%rcx), %r11d       # Load *head -> %r11d

    # Calculate available elements in the circular buffer
    movl %r11d, %r12d        # Copy head -> %r12d
    subl %r10d, %r12d        # head - tail
    cmpl $0, %r12d
    jge .calc_avail          # If head >= tail, use current difference
    addl %esi, %r12d         # If head < tail, wrap around (head + length - tail)

.calc_avail:
    cmpl %r8d, %r12d         # Compare available elements with n
    jl .fail                 # If n > available elements, return 0

    # Save n into a register for loop control
    movl %r8d, %r13d         # n -> %r13d

.loop:
    cmpl $0, %r13d           # Check if n == 0
    je .success              # If done, return success

    # Move the oldest element from the buffer to the array
    movl (%rdi, %r10, 4), %r14d   # Load buffer[tail] -> %r14d
    movl %r14d, (%r9)             # Store it in array
    addq $4, %r9                  # Move array pointer forward

    # Update tail pointer
    addl $1, %r10d                # Increment tail
    cmpl %esi, %r10d              # Compare tail with length
    jl .skip_wrap                 # If tail < length, skip wrap-around
    xorl %r10d, %r10d             # Wrap around (tail = 0)

.skip_wrap:
    decl %r13d                    # Decrement n
    jmp .loop                     # Repeat the loop

.success:
    # Store updated tail value
    movl %r10d, (%rdx)            # Store new tail -> *tail
    movl $1, %eax                 # Return success (1)
    jmp .cleanup

.fail:
    movl $0, %eax                 # Return failure (0)

.cleanup:
    # Restore caller-saved registers
    popq %r14
    popq %r13
    popq %r12
    popq %r11
    popq %r10
    ret
