public class Palindrome {
    class Node {
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static Node getMid(Node head){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        } 
        return slow;
    }
    static Node reverse(Node head){
        Node curr=head;
        Node next=null;
        Node prev=null;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
    static boolean check(Node head){
        if(head==null || head.next==null){
            return true;
        }
        Node mid=getMid(head);
        Node firstHead=head;
        Node secondHead=reverse(mid);
        while(secondHead!=null){
            if(firstHead.data!=secondHead.data){
                reverse(secondHead);
                return false;
            }
            firstHead=firstHead.next;
            secondHead=secondHead.next;

        }
        reverse(secondHead);

        return true;
    }
    public static void main(String args[]){
        Palindrome list=new Palindrome();
        Node head=list.new Node(1);
        head.next=list.new Node(2);
        head.next.next=list.new Node(3);
        head.next.next.next=list.new Node(2);
        head.next.next.next.next=list.new Node(1);
        boolean isPalindrome=check(head);
        if(isPalindrome){
            System.out.println("The linked list is a palindrome");
        }else{
            System.out.println("The linked list is not a palindrome");
        }
    }
}
