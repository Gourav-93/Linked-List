class Node {
    int data;
    Node next;
}

public class AddAtFrist {
    static void getList(Node Head) 
    {
        Node Current = Head;
        while (Current != null) {
            System.out.print(Current.data);
            Current = Current.next;
            System.out.print(" -> ");
        }
        System.out.println("null ");

    }

    public static void main(String[] args) {
        Node Head = new Node();
        Head.data = 10;
        Head.next = null;

        Node Current = new Node();
        Current.data = 20;
        Current.next = null;

        Head.next = Current;

        Current = new Node();
        Current.data = 30;
        Current.next = null;

        Head.next.next = Current;
        getList(Head);

    }

}
