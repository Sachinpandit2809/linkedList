class Node {
  int data;
  Node? next;

  Node(this.data);
}

class FirstLinkedList {
  Node? head;
  Node? tail;

  void addFirst(int data) {
    Node newNode = Node(data);
    if (head == null) {
      head = tail = newNode;
      return;
    }
    newNode.next = head;
    head = newNode;
  }

  void addLast(int data) {
    Node newNode = Node(data);
    if (head == null) {
      head = tail = newNode;
      return;
    }
    tail!.next = newNode;
    tail = newNode;
  }

  void printList() {
    if (head == null) {
      print("LL is empty");
      return;
    }
    Node? temp = head;
    while (temp != null) {
      print("${temp.data}  (${temp.next == null?"null": temp.next!.data}) -> ");
      temp = temp.next;
    }
    print("null");
  }
}

void main() {
  FirstLinkedList ll = FirstLinkedList();
  ll.addFirst(9);
  ll.addFirst(2);
  ll.addLast(3);
  ll.addLast(4);
  ll.addFirst(2);
  ll.addLast(3);
  ll.addLast(4);
  ll.printList();
}
