import java.util.Scanner;
import java.util.ArrayList;
public class Main{
public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int result=0;
        ArrayList<Integer> store =new ArrayList<>();
        System.out.println("Please Entre First Number:");
        int first =input.nextInt();
        System.out.println("Please Entre Second Number:");
        int sec =input.nextInt();
        System.out.println("Enter 1 to addition the numbers\n" +
                "\n" +
                "Enter 2 to subtraction the numbers\n" +
                "\n" +
                "Enter 3 to multiplication the numbers\n" +
                "\n" +
                "Enter 4 to division the numbers\n" +
                "\n" +
                "Enter 5 to modulus the numbers\n" +
                "\n" +
                "Enter 6 to find minimum number\n" +
                "\n" +
                "Enter 7 to find maximum number\n" +
                "\n" +
                "Enter 8 to find the average of numbers\n" +
                "\n" +
                "Enter 9 to print the last result in calculator\n" +
                "\n" +
                "Enter 10 to print the list of all results in calculator");
        int choice=input.nextInt();
        if(choice ==1){
            result=addition(first, sec);
            store.add(result);
            System.out.println("Result: " +result);
        }else if (choice ==2){
            result=subtraction(first, sec);
            store.add(result);
            System.out.println("Result: " +result);
        }else if (choice ==3){
            result=multiplication(first, sec);
            store.add(result);
            System.out.println("Result: " +result);

        }else if (choice ==4){
            result=division(first, sec);
            store.add(result);
            System.out.println("Result: " +result);

        }else if (choice ==5){
            result=modulus(first, sec);
            store.add(result);
            System.out.println("Result: " +result);

        }else if (choice ==6){
            result=minimum(first, sec);
            store.add(result);
            System.out.println("Result: " +result);

        }else if (choice ==7){
            result=maximum(first, sec);
            store.add(result);
            System.out.println("Result: " +result);

        }else if (choice ==8){
            result=average(first, sec);
            store.add(result);
            System.out.println("Result: " +result);

        }else if (choice ==9){
            result=store.getLast();
            System.out.println("Result: " +result);
        }else if (choice ==10){
            System.out.println("Result: " +store);
        }else{
            System.out.println("Please Entre a valid Number!");
        }
    }
    public static int addition(int f,int s){
        return f+s;
    }
    public static int subtraction(int f,int s){
        return f-s;
    }
    public static int multiplication(int f,int s){
        return f*s;
    }
    public static int division(int f,int s){
        return f/s;
    }
    public static int modulus(int f,int s){
        return f%s;
    }
    public static int minimum(int f,int s){
        if(f>s){
            return s;
        }
        return f;
    }
    public static int maximum(int f,int s){
        if(f<s){
            return s;
        }
        return f;
    }
    public static int average(int f,int s){
        return f+s/2;
    }

}
