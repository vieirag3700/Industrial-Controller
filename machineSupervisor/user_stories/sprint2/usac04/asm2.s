 .section .text
  .global get_number_binary

 get_number_binary:

  movl %edi, %eax

  movl $0, %ebx           #inicalizar contador de dígitos (binário)


 cicle:          #dividir por 2 até quociente=0

  movl $2, %ecx      #preparar para dividr por 2

  movl $0, %edx      #garantir que edx é 0 para não influenciar na divisão

  divl %ecx         #quociente em eax e resto em edx

  movl %edx, %r9d
  addl $'0', %r9d         #transformar em string(ao adicionar o código ASCII de 0 a algum dígito obtemos o código ASCII desse dígito
  movb %r9b, (%rsi)       #coloca em cmd
  decq %rsi

  movb $',', (%rsi)       #coloca vírgula no cmd
  decq %rsi

  incl %ebx               #aumentar contador

  cmpl $0, %eax       #verificar se quociente é 0
  je end1

  jmp cicle

 end0:

  movl $0, %eax

  ret

 end1:

  movl $1, %eax

  ret