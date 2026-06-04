package linkedlist.single;

public class UtilityMethods {
    public static Node createSampleList(int[] dataArray){
        Node head = new Node(dataArray[0]);
        Node result = head;
        for (int i=1;i< dataArray.length;i++){
            Node newNode = new Node(dataArray[i]);
            result.next=newNode;
            result=result.next;
        }
        return head;
    }

    public static void printLinkedList(Node head){
        while (head != null){
            if (head.next != null)
                System.out.print(head.data+" -> ");
            else
                System.out.println(head.data);
            head=head.next;
        }
    }

    public static int length(Node head){
        int count =0;
        while (head != null){
            count++;
            head=head.next;
        }
        return count;
    }

    public static Node middleOfLinkedList(Node head){
        Node fast = head;
        Node slow = head;

        while (fast != null && fast.next != null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }

}
