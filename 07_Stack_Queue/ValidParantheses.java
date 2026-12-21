import java.util.*;
import java.util.Stack;

public class ValidParantheses {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        boolean result = validParantheses(s);
        System.out.print(result);
    }
    public static boolean validParantheses(String s){
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if( ch == '(' || ch == '[' || ch == '{'){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()) return false;

                char top = stack.peek();
                
                if(ch == ')' && top == '('
                    || ch == ']' && top == '['
                    || ch == '}' && top == '{'
                ){
                    stack.pop();
                }
                else{
                    return false;
                }
            }
        }
        return stack.isEmpty();
    } 
}
