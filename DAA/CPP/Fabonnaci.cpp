#include <iostream>
using namespace std;

// Function 1: Fibonacci using iteration (clean version)
void fibonacciIterative(int n) {
    int n1 = 0, n2 = 1;

    for (int i = 0; i < n; i++) {
        if (i == 0) {
            cout << n1 << " ";
        } else if (i == 1) {
            cout << n2 << " ";
        } else {
            int n3 = n1 + n2;
            cout << n3 << " ";
            n1 = n2;
            n2 = n3;
        }
    }
    cout << endl;
}

// Function 2: Fibonacci using recursion (unchanged)
int fibonacciRecursive(int n) {
    if (n == 0) return 0;
    if (n == 1) return 1;
    return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
}

// Function to print first n Fibonacci numbers using recursion
void printFibonacciRecursive(int n) {
    for (int i = 0; i < n; i++) {
        cout << fibonacciRecursive(i) << " ";
    }
    cout << endl;
}

int main() {
    int n;

    cout << "Enter the number of Fibonacci elements: ";
    cin >> n;

    cout << "\nFibonacci Series (Iterative): ";
    fibonacciIterative(n);

    cout << "Fibonacci Series (Recursive): ";
    printFibonacciRecursive(n);

    return 0;
}