public class CustomStack {
    Node top;
    int size = 0;
    public void push(int x) {
        Node n = new Node(x);
        n.next = top;
        top = n;
        size++;
    }
    public int pop() {
        if (top == null)
        throw new RuntimeException("Stack is empty.");
        int val = top.data;
        top = top.next;
        size--;
        return val;
    }
    public boolean isEmpty() {
        return top == null;
    }

    public int peek() {
    if (top == null) {
        throw new RuntimeException("Stack is empty.");
    }
    return top.data;
}

    public void insertAt(int value, int position) {
        if (position == 1) {
            push(value);
            return;
        }
        CustomStack temp = new CustomStack();
        for (int i = 1; i < position; i++) {
            temp.push(this.pop());
        }
        this.push(value);
        while (!temp.isEmpty()) {
            this.push(temp.pop());
        }
    }
    public static void main(String[] args) {
        CustomStack custom = new CustomStack();
        custom.push(1);
        custom.push(2);
        custom.push(3);
        custom.push(4);
        System.out.println("Ayo kita intip paling atas: "+ custom.peek());
        System.out.print("Custom Stack: ");
        custom.insertAt(5, 4);
        System.out.println("Setelah insertAt(5, 4):");
        while (!custom.isEmpty()) {
            System.out.print("[" + custom.pop() + "]");
        }
        System.out.println("End.");

    }
}