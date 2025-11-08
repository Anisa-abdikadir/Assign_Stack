package StackAssignment;

public class Tester {
    public static void main(String[] args) {
        Array_Stack fruit=new Array_Stack(3);

//        ArrayStack fruit new= ArrayStack (3);
        fruit.push("Orange");
        fruit.push("Tomato");
        fruit.push("Lemon");
        fruit.push("Mango"); // will expand automatically

        fruit.showAll();

        System.out.println("---------------------------");

        String removed = fruit.pop();
        System.out.println("Popped element: " + removed);
        System.out.println("Top element now: " + fruit.peek());
        System.out.println("Stack size: " + fruit.size());
        System.out.println("Is empty? " + fruit.isEmpty());
    }
    }


