package linkedlist.single;

import static linkedlist.single.UtilityMethods.*;

public class linkedListMain {
    static void main() {
        int[] dataArray = {1,2,3,4,5,6};
        Node head = createSampleList(dataArray);
        printLinkedList(head);
        System.out.println("Length of Linked List : "+length(head));
        System.out.println("Middle Node Of LinkedList : "+middleOfLinkedList(head).data);
    }
}
