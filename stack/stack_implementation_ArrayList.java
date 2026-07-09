import java.util.*;
public class stack_implementation_ArrayList {
    static class Stack{
        ArrayList<Integer> list=new ArrayList<>();

        public boolean isEmpty(){
            return list.size()==0;
        }

        //push function
        public void push(int data){
            list.add(data);
        }

        //pop function
        public int pop(){
            if(isEmpty()){
                return -1;
            }
            int top=list.get(list.size()-1);  //get the last element of the size
            list.remove(list.size()-1);
            return top;
        }
        //peek function
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return list.get(list.size()-1);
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