import java.util.Scanner;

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
    static int size;
    
    public static void addFirst(int data){
        Student newStudent  = new Student(data);
        size++;
        if(head == null){
            head = tail = newStudent;
            return;
        }

        newStudent.next = head;
        head = newStudent;
    }
    public static void addInMiddle(int data, int idx){
        Student newStudent = new Student(data);
        size++;

        Student temp  = head;
        int i = 0;

        while (i<idx - 1) {
            temp = temp.next;
            i++;
        }
        newStudent.next = temp.next;
        temp.next = newStudent;
        
    }

    public static void addLast(int data){
        Student newStudent  = new Student(data);
        size++;

        if(tail == null){
            head = tail = newStudent;
            return;
        }
        tail.next = newStudent;
        tail = newStudent;
    }
    public static void addMid(int idx , int data){
        Student newStudent  =  new Student(data);
        size++;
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
     
    public static int removeFirst(){

       if (head !=null) {
         int data = head.data;
        head = head.next;
        size--;
        return data;
        
       }
       return 0;
    }

    public static void main(String[] args) {
    //    int num;

    //   do {
    //      System.out.println("pls enter what do you want to do?");
    //     System.out.println("1 Insertion at front");
    //     System.out.println("2 Insertion at middle");
    //     System.out.println("3 Insertion at end");
    //     System.out.println("4 Display");
    //     System.out.println("press any to exit!");

    //     Scanner sc = new Scanner(System.in);
    //     num  = sc.nextInt();
    //      switch (num) {
    //         case 1:
    //             System.out.println("Enter the number");
    //             int data = sc.nextInt();
    //                 addFirst(data);
    //             break;
    //         case 2:
    //             System.out.println("Enter the number and index");
    //             int data1 = sc.nextInt();
    //             int index = sc.nextInt();

    //             addInMiddle(data1, index);
    //             break;
    //         case 3:
    //             System.out.println("Enter the number");
    //             int data3 = sc.nextInt();
    //             addLast(data3);
    //         break;
    //         case 4:
    //         printLinkedList(head);
    //         break;
    //         default:
    //             break;
    //     }
    //     sc.close();

    //    } while (num == 1 || num == 2 || num==3 || num == 4);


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
        System.out.println("Size of the LinkedList -> " + size);
        removeFirst();
         printLinkedList(head);
        System.out.println("Size of the LinkedList -> " + size);


    }
}
