public class Intersectionof2 {
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static Node getIntersectionNode(Node headA, Node headB){
        if(headA==null || headB==null){
            return null;
        }
        Node a=headA;
        Node b=headB;
        while(a!=b){
            if(a!=null){
                a=a.next;
            }else{
                a=headB;
            }
            if(b!=null){
                b=b.next;
            }else{
                b=headA;
            }
        }
        return a;
    }
    public static void main(String args[]){
        Intersectionof2 list=new Intersectionof2();
        Node headA=list.new Node(1);
        headA.next=list.new Node(2);
        headA.next.next=list.new Node(3);
        Node headB=list.new Node(4);
        headB.next=list.new Node(5);
        headB.next.next=headA.next;
        Node intersectionNode=getIntersectionNode(headA,headB);
        if(intersectionNode!=null){
            System.out.println("Intersection at node with data: "+intersectionNode.data);
        }else{
            System.out.println("No intersection");
        }
    }
}
