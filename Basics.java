public class Basics {
    public static Node head;
    public static Node tail;
    public static void addFirst(int data){
        Node node = new Node(data);
        if(head == null){
            head = tail = node;
            return;
        }                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       
        node.next = head ;
        head = node;


    }
       public static void recursivePrint(Node node)  {
        if(node == null){
            return ;
        }
        System.out.print(node.data + " ");

        recursivePrint(node.next);
    
       }
     public static   void printLinkedList(){
            if(head == null){
                System.out.println("Linked list is empty ");
                return ;
            }
            Node temp = head;
            while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
      

       
    }
    public static void main(String[] args) {
        // Node a = new Node(3);
        // Node b = new Node(13);
        // Node c = new Node(38);
        // Node d = new Node(83);
        // Node e = new Node(73);

        // a.next = b;
        // b.next = c;
        // c.next = d;
        // d.next = e;
addFirst(1);
addFirst(2);

addFirst(3);
addFirst(4);
addFirst(5);
 printLinkedList();
 recursivePrint(head);

        
        
    }
}
