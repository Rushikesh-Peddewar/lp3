import java.util.Scanner;

public class daa1{

    public static int fib(int n){
        if (n ==0 || n==1){
            return n;
        }
        else{
            return fib(n-1)+fib(n-2);
        }
    }

    public static int fib2(int n){
         if (n ==0 || n==1){
            return n;
        }
        int a=0;
        int b=1;
        int c;
        for(int i=2; i<=n;i++){
            c=a+b;
            a=b;
            b=c;
        }
        return b;
    }
    public static void main(String[] args) {
        while(true){
        int ch;
        System.out.println("Choose option");
        System.out.println("1. recursive");
        System.out.println("2. non recursive");
        System.out.println("Enter your choice: ");
        Scanner sc = new Scanner(System.in);
        ch = sc.nextInt();
        
        

        if(ch == 1){
            int n1;
            System.out.println("Enter value of n");
            Scanner sc1  =  new Scanner(System.in);
            n1 = sc1.nextInt();
            System.out.println(fib(n1));
            
        }
        else if(ch ==2){
            int n2;
            System.out.println("enter n: ");
            Scanner sc2  =  new Scanner(System.in);
            n2 = sc2.nextInt();
            System.out.println(fib2(n2));

        }
    }

        //System.out.println(fib(1));
        //System.out.println(fib2(5));
    
    }
}