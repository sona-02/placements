import java.util.*;
public class push_at_bottom{
    public static void pushAtBottom(int data, Stack<Integer> s){  //helper function 
        if(s.isEmpty()){    //base case
            s.push(data);
            return;
        }
        
        //remove top
        int top=s.pop();
        pushAtBottom(data, s);
        s.push(top); //backtracking after the recursion is complete
    }
    public static void main(String[] args){
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        
        pushAtBottom(4, s);
        
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}