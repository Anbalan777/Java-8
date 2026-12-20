package Variablearguments;

public class Varargs {

    // Varargs allows a method to accept any number of arguments.
    // Varargs must always be the last parameter in a method.

    static int[] values(int... vals) {

        // Returns all the passed arguments as an integer array.
        return vals;
    }

    public static void main(String[] args) {

        // Passing multiple arguments to the varargs method.
        int arr[] = values(1, 2, 23, 4, 34, 4, 5, 6);

        // Traversing the returned array using a for loop.
        for (int i = 0; i < arr.length; i++) {

            // Printing each array element.
            System.out.println(arr[i]);
        }
    }
}