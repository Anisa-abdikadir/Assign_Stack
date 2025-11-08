package StackAssignment;

import java.util.Arrays;
import java.util.EmptyStackException;

public class Array_Stack {
    private static final int DEFAULT_CAPACITY = 3;
    private int topIndex;
    private String[] elements;
    //    defaul constructure
    public Array_Stack(){
        this(DEFAULT_CAPACITY);
    }
    public Array_Stack(int initialSize){
        elements = new String[initialSize];
        topIndex = 0;
    }
    // push method
    public void push(String item) {
        if (size() == elements.length)
            expand();

        elements[topIndex] = item;
        topIndex++;
    }
    public void expand() {
        elements= Arrays.copyOf(elements, elements.length * 2);

    }
    //    pop
    public String pop() throws EmptyStackException {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        topIndex--;
        String removed = elements[topIndex];
        elements[topIndex] = null;
        return removed;
    }
    //peek
    public String peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return elements[topIndex - 1];
    }
    //check
    public boolean isEmpty() {
        return topIndex == 0;
    }
    // return size
    public int size() {
        return topIndex;
    }
    // display all elements
    public void showAll() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Current Stack Elements:");
            for (int i = topIndex - 1; i >= 0; i--) {
                System.out.println(elements[i]);
            }
        }
        System.out.println();
    }

}

