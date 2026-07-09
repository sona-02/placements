import java.util.*;

//reverse() removes every element until the stack is empty. Then, during backtracking, 
//it calls pushAtBottom() for each removed element. pushAtBottom() recursively removes the current stack
//until it becomes empty, inserts the new element at the bottom, and then restores all the removed elements.

public class reverse_stack{
    //helper function
    public static void pushAtBottom(int data, Stack<Integer> s){
        if(s.isEmpty()){   //base case
            s.push(data);
            return;
        }
        int top=s.pop();
        pushAtBottom(data,s);
        s.push(top);  //backtracking each recursive call
    }

    public static void reverse(Stack<Integer> s){
        if(s.isEmpty()){  //base case
            return;
        }
        int top=s.pop();
        reverse(s);
        pushAtBottom(top, s);  //backtracking each recursive call
    }
    public static void main(String[] args){
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);

        reverse(s);
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}