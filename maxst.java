class maxst {
    public static class Arraystack {
        static final int max_size = 30;
        int[] arr = new int[max_size];
        int top;

        Arraystack() {
            top = -1;
        }

        void push(int val) {
            if (top == max_size - 1)
                throw new IndexOutOfBoundsException("Stack is full");
            arr[++top] = val;
        }

        int pop() {
            if (top == -1)
                throw new IndexOutOfBoundsException("Stack is empty");
            return arr[top--];
        }

        int peek() {
            if (top == -1)
                throw new IndexOutOfBoundsException("Stack is empty");
            return arr[top];
        }

        void display() {
            if (top == -1) {
                System.out.println("Stack is empty");
                return;
            }
            for (int i = 0; i <= top; i++) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String[] args) {
        Arraystack a = new Arraystack();
        a.push(8);
        a.push(10);
        a.push(6);
        a.pop();
        System.out.println("Top element is: " + a.peek());  
        a.display();
    }
}
