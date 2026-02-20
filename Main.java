
class Node{
    int data;
    Node next;

    Node(int val){
        data = val;
        next = null;
    }
}

class Solution{
    public Node deleteTail(Node head){
        if( head.next == null || head == null){
            return null;
        }
        Node curr = head;
        while(curr.next.next != null){
            curr = curr.next;
        }
        curr.next = null;
        return head;
    }

}

public class Main {
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);

        Solution obj = new Solution();
        head = obj.deleteTail(head);

        // Print list after deletion
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}