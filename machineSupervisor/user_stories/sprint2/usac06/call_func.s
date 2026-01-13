.section .data

.section .text
	.global dequeue_value

# int dequeue_value(int* buffer, int length, int* tail, int* head, int* value);

# Objective:
# - Extract the oldest value in the buffer.
# - Copy the value onto 'value' to later be displayed.
# - Update buffer accordingly.

# Key steps:
# - Validate value
# - If empty, dequeue cannot be performed.
# - Copy value in position of index = tail onto memory location pointed by int* value.
# - Update tail index accordingly.

# Arguments:
# %rdi = buffer (int * - integer pointer to an array)
# %rsi = length (int - 32 bit integer) or %esi = length
# %rdx = tail (int * - integer pointer)
# %rcx = head (int * - integer pointer)
# %r8 = value (int * - integer pointer)

dequeue_value:

# Prologue
	pushq %rbp
	movq %rsp, %rbp

# Validate the values of head and tail (0 <= head < length && 0 <= tail < length)
	cmpl $0, (%rdx)							# Compare 0 with tail.
	jl end									# If tail < 0 then jump to error.
	cmpl %esi, (%rdx)						# Compare buffer length with tail.
	jge error								# If tail >= length then jump to error.

	cmpl $0, (%rcx)							# Compare 0 with head.
	jl error								# If head < 0 then jump to error.
	cmpl %esi, (%rcx)						# Compare buffer length with head.
	jge error								# If head >= length then jump to error.

# Validate if buffer is empty when tail==head. If empty, then buffer cannot be dequeued.
	movl (%rdx), %eax						# Copy value of tail onto %eax register (%eax = tail).
	cmpl (%rcx), %eax						# Compare head with tail.
	je error								# If head==tail, then buffer is empty. Jump to error.

# Dequeue value by moving tail to the next oldest position

	movl (%rdi, %rax, 4), %r9d				# Copy the value that will be removed onto %r9d register.
	movl %r9d, (%r8)						# Transfer the value in %r9d into the memory location pointed by %r8 (the value pointer).

	incl %eax								# Increment value in %eax by 1 (%eax = tail + 1).
	cmpl %esi, %eax							# Compares the length of the buffer with the incremented tail index in %eax.
	jl update_tail							# If the buffer index of tail is lower than the length, jump to update_tail.
	movl $0, %eax							# If tail = length, then tail value before the enqueue was the buffers last index. This means tail should jump back to the beginning of the buffer (tail index = 0).

update_tail:
	movl %eax, (%rdx)						# Move new index value for tail into memory location pointed by %rdx.
	movl $1, %eax
	jmp end									# After the space is made for the new value and the tail is updated, jump to end.

error:
	xorq %rax, %rax							# Reset the entirety of the rax register to ensure that eax holds 0 as the return value.

end:
# Epilogue
	movq %rbp, %rsp
	popq %rbp
	ret

