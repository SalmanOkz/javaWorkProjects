package practice;

import java.util.EmptyStackException;


public class Stack {
	private int[] stack;
    private int top;
    private static final int DEFAULT_CAPACITY = 10;

    public void SimpleStack() {
        stack = new int[DEFAULT_CAPACITY];
        top = -1;
    }

    public void push(int value) {
        if (top == stack.length - 1) {
            resize();
        }
        stack[++top] = value;
        System.out.println("Pushed " + value + " onto the stack");
    }

    public int pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        int poppedValue = stack[top--];
        System.out.println("Popped " + poppedValue + " from the stack");
        return poppedValue;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack[top];
    }

    private void resize() {
        int newCapacity = stack.length * 2;
        int[] newStack = new int[newCapacity];
        System.arraycopy(stack, 0, newStack, 0, stack.length);
        stack = newStack;
    }

	public static void main(String[] args){
	Stack stack = new Stack();

    stack.push(10);
    stack.push(20);
    stack.push(30);

    System.out.println("Top element of the stack: " + stack.peek());

    stack.pop();
    stack.pop();

    System.out.println("Is the stack empty? " + stack.isEmpty());

    stack.pop(); // This will r

	}

}