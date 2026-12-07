package gr.aueb.cf.ch6;

/**
 * Υλοποιεί μια λογική Last In First Out (LIFO) με πίνακα
 */
public class StackApp {

    static int [] stack = new int[10];
    static int top = -1;

    public static void main(String[] args) {
        int num = 0;

        push(1);
        push(2);
        push(3);
        printStack();
        num = pop();
        System.out.println("Poppped: " + num);
        printStack();



    }



    public static void push(int num) {
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }

//        top++;
//        stack[top] = num;
        stack[++top] = num;

    }

    public static int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        int num = stack[top];
        top--;
        return num;
    }



    public static boolean isFull() {
        return top == stack.length - 1;
    }

    public static boolean isEmpty() {
        return top == -1;
    }

    public static void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
        System.out.println();

    }
}

