class Stack {
    int[] stck = new int[5];
    int top;
    Stack() {
        top = -1;
    }
    void push(int item) {
        if (top == 4)
            System.out.println("Stack is full");
        else
            stck[++top] = item;
    }
    int pop() {
        if (top < 0) {
            System.out.println("Stack underflow");
            return -1;
        } else
            return stck[top--];
    }
}
public class LabExercise10 {
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Popped: " + s.pop());
        System.out.println("Popped: " + s.pop());
    }
}