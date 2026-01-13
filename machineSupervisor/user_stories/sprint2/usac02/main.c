#include <stdio.h>

extern int get_number_binary(int n, char* bits);

int main() {
    int value = 26;  // Example value (binary: 11010)
    char bits[5];    // Array to store binary digits

    // Call the assembly function
    int res = get_number_binary(value, bits);

    // Print the result
   printf("%d: %d , %d , %d , %d , %d\n", res, bits[4], bits[3], bits[2], bits[1], bits[0]);

    return 0;
}


