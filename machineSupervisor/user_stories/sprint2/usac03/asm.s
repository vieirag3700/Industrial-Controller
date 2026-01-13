.section .text
.globl get_number

get_number:
    # RDI = char* str (input string)
    # RSI = int* n (pointer to result)

    mov $0, %eax            # Return value (success or failure)
    mov $0, %r8             # Negative flag
    movl $0, (%rsi)         # Initialize *n to 0

skip_whitespace:
    # Skip leading whitespace
    movb (%rdi), %cl
    cmpb $0, %cl            # Check end of string
    je handle_empty         # Handle empty string
    cmpb $' ', %cl
    je increment_ptr
    cmpb $'\t', %cl
    je increment_ptr
    cmpb $'-', %cl
    je invalid_input        # Reject negative numbers
    cmpb $'+', %cl
    je increment_ptr
    jmp check_first_digit

increment_ptr:
    inc %rdi                # Increment the pointer
    jmp skip_whitespace

handle_empty:
    movl $-1, (%rsi)        # Set *n to -1 for empty string
    movl $0, %eax           # Return 0 (failure)
    ret

check_first_digit:
    movb (%rdi), %cl
    cmpb $'0', %cl
    jl invalid_input        # Invalid if less than '0'
    cmpb $'9', %cl
    jg invalid_input        # Invalid if greater than '9'
    sub $'0', %cl           # Convert ASCII digit to integer
    movsbl %cl, %ecx
    movl %ecx, (%rsi)       # Store initial digit in *n
    inc %rdi                # Move to the next character
    jmp digit_loop

digit_loop:
    movb (%rdi), %cl
    cmpb $0, %cl            # End of string
    je store_result
    cmpb $' ', %cl          # Allow trailing spaces
    je check_trailing_spaces
    cmpb $'\t', %cl
    je check_trailing_spaces
    cmpb $'0', %cl
    jl invalid_input        # Reject non-digit characters
    cmpb $'9', %cl
    jg invalid_input        # Reject non-digit characters
    sub $'0', %cl           # Convert ASCII digit to integer
    movsbl %cl, %ecx
    movl (%rsi), %r9d       # Load current result from *n
    imull $10, %r9d         # Multiply by 10
    add %ecx, %r9d          # Add the new digit
    movl %r9d, (%rsi)       # Store updated result in *n
    inc %rdi                # Move to the next character
    jmp digit_loop

check_trailing_spaces:
    inc %rdi
    movb (%rdi), %cl
    cmpb $0, %cl
    je store_result         # End of string after spaces
    cmpb $' ', %cl
    je check_trailing_spaces
    cmpb $'\t', %cl
    je check_trailing_spaces
    jmp invalid_input       # Invalid if non-space found

store_result:
    movl $1, %eax           # Return 1 (success)
    ret

invalid_input:
    movl $-1, (%rsi)        # Set *n to -1 for invalid input
    movl $0, %eax           # Return 0 (failure)
    ret
