public class LinkedList {
    public static class Student{
        int data;
        Student next;
        Student(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Student head;
    public static Student tail;
    
    public static void addFirst(int data){
        Student newStudent  = new Student(data);
        if(head == null){
            head = tail = newStudent;
            return;
        }
        newStudent.next = head;
        head = newStudent;
    }

    public static void addLast(int data){
        Student newStudent  = new Student(data);

        if(tail == null){
            head = tail = newStudent;
            return;
        }
        tail.next = newStudent;
        tail = newStudent;
    }
    public static void addMid(int idx , int data){
        Student newStudent  =  new Student(data);
        Student temp =  head;
        int i = 0;
        while (i < idx-1){
            temp = temp.next;
            i++;
        }
        // i = idx - 1
        newStudent.next = temp.next;
        temp.next = newStudent;
    }

    public static void printLinkedList(Student head){
        Student temp = head;
        while (temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }
    public static void main(String[] args) {
        addFirst(10);
        addFirst(11);
        addFirst(12);
        addFirst(13);
        addFirst(14);
        addFirst(15);
        addFirst(16);
        addLast(24);
        addMid(4, 90);

        printLinkedList(head);

    }
}
