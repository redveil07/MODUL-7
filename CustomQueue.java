public class CustomQueue {
    private Node head, tail;
    private int size = 0;

    public void enqueue(int x) {
        Node n = new Node(x);
        if (tail != null) tail.next = n;
        tail = n;
        if (head == null) head = tail;
        size++;
    }

    public void print(){
        Node sekaranng=head;
        System.out.print("Isi Queue sekarang: ");
        if(sekaranng==null) {
            System.out.println("[kosong]");
            return;}
        while(sekaranng!=null) {
            System.out.print("[" + sekaranng.data + "] ");
            sekaranng=sekaranng.next;}
        System.out.println();}

    public int peek(){
        if(head == null)
            throw new RuntimeException("Queue is empty.");
        return head.data;
    }


    public int dequeue() {
        if (head == null)
            throw new RuntimeException("Queue is empty.");
        int val = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return val;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public static void main(String[] args) {
        CustomQueue queue = new CustomQueue();
        queue.enqueue(5);
        queue.enqueue(15);
        queue.enqueue(25);
        System.out.println("Intippppp: "+queue.peek());
        queue.dequeue();
        queue.enqueue(35);
        queue.enqueue(45);
        queue.print();
        System.out.println("Intippppp: "+queue.peek());
        System.out.print("Custom Queue: ");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println();
        queue.print();

    }
}