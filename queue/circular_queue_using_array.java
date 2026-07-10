public class circular_queue_using_array{
    static class Queue{
        static int arr[];
        static int size;
        static int rear=-1;
        static int front=-1;
        //queue constructor
        Queue(int n){
            arr=new int[n];
            this.size=n;
        }
        public static boolean isEmpty(){
            return rear==-1 && front==-1;
        }

        public static boolean isFull(){
            return (rear+1)%size==front;
        }

        //enqueue TC: O(1)
        public static void enqueue(int data){
            if(isFull()){
                System.out.println("Queue is fill");
                return;
            }
            if(front==-1){
                front=0;
            }
            rear=(rear+1)%size;
            arr[rear]=data;
        }
        //dequeue TC: O(1)
        public static int dequeue(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            int result=arr[front];
            //single element condition
            if(rear==front){
                rear=front=-1;
            }
            else{
                front=(front+1)%size;
            }
            return result;
        }

        //peek TC: O(1)
        public static int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
    }
public static void main(String[] args){
    Queue q=new Queue(5);
    q.enqueue(1);
    q.enqueue(2);
    q.enqueue(3);
    q.enqueue(4);
    q.enqueue(5);
    System.out.println("deleted element" +q.dequeue());
    q.enqueue(6);
    System.out.println("deleted element" +q.dequeue());
    q.enqueue(7);
    while(!q.isEmpty()){
        System.out.println(q.peek());
        q.dequeue();
        }
    }
}