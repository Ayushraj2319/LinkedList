import java.util.*;
public class CycleDetection{
    public class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node cycle(Node head){
        Node slow=head;
        Node fast=head;
        int length=0;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                Node temp=slow;
                do{
                    temp=temp.next;
                    length++;
                }while(temp!=slow);
                break;
            }
        }
        if(length==0){
            return null;
        }
        Node s=head;
        Node f=head;
        while(length>0){
            s=s.next;
            length--;
        }
        while(s!=f){
            s=s.next;
            f=f.next;
        }
        return s;
    }
    public static void main(String[] args){
        CycleDetection cd=new CycleDetection();
        Node head=cd.new Node(1);
        head.next=cd.new Node(2);
        head.next.next=cd.new Node(3);
        head.next.next.next=cd.new Node(4);
        head.next.next.next.next=head.next;
        Node cycleNode=cd.cycle(head);
        if(cycleNode!=null){
            System.out.println("Cycle detected at node with data: "+cycleNode.data);
        }else{
            System.out.println("No cycle detected");
        }
    }
}