public class stack_implementation_LL {
    static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            next=null;
        }
    }
    static class Stack{
        public Node head;  //if head is static all ll use the same head 
        public boolean isEmpty(){
            return head==null;
        }
        //push function
        public void push(int data){
            Node newNode=new Node(data);
            if(isEmpty()){
                head=newNode;
                return;
            }
            newNode.next=head;
            head=newNode;
        }
        
        //pop function
        public int pop(){
            if(isEmpty()){
                return -1;
            }
            int top=head.data;
            head=head.next;
            return top;
        }

        //peek function
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }
    }
public static void main(String [] args){
    Stack s=new Stack();
    s.push(1);
    s.push(2);
    s.push(3);
    s.push(4);
    while(!s.isEmpty()){
        System.out.println(s.peek());
        s.pop();
        }
    }
}