class Node{
    int data;
    Node next;

    Node(int data1, Node next1){
        this.data = data1;
        this.next = next1;
    }

    Node (int data1){
        this.data = data1;
        this.next = null;
    }
}

class Solution{

    public Node insertAtHead(Node head, int newData){
        Node newNode = new Node(newData,head);
        return newNode;
    }

    public void printList(Node head){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();

    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();

        // Creating a sample linked list: 2 -> 3
        Node head = new Node(2);
        head.next = new Node(3);

        System.out.print("Original List: ");
        sol.printList(head);

        // Inserting new node at head
        head = sol.insertAtHead(head, 1);

        System.out.print("After Insertion at Head: ");
        sol.printList(head);
    }
}