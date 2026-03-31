import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class kuohao {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter bracket:");
        String str=sc.nextLine();
        sc.close();

        Queue <Character> stk=new ArrayDeque<>();

        char[] tochar=str.toCharArray();

        for (char t : tochar) {
            if(t=='[' || t=='{' || t=='('){
                stk.add(t);
            }else if(t==']' || t=='}' || t==')'){
                if(stk.isEmpty()){
                    System.out.println("The brackets don't banlanced or paried.");
                    return;
                }
                if((t==']' && stk.peek()!='[') || (t=='}' && stk.peek()!='{') || (t==')' && stk.peek()!='(')){
                    System.out.println("The brackets don't banlanced or paried.");
                    return;
                }
                stk.poll();
            }
        }

        if (stk.isEmpty()) {
            System.out.println("The brackets are banlanced and paired.");
        }else{
            System.out.println("The brackets don't banlanced or paried.");
        }

        
    }
}
