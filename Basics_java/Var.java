package Basics_java;

import java.util.Scanner;

public class Var {
    public void non_static() {
        System.out.println("It belong to object hence obj is created");
    }

    public static void Array(Scanner sc) {
        // declared and created an array
        int n[] = new int[2];
        String s[] = new String[2];
        for (int i = 0; i < n.length; i++) {
            System.out.println("enter num");
            n[i] = sc.nextInt();
            sc.nextLine();
            System.out.println("enter name");
            s[i] = sc.nextLine();
        }
        System.out.println("array elements:");
        for (int j = 0; j < n.length; j++) {
            System.out.println(n[j] + ":" + s[j]);
        }

    }
    public static void loops(int n){
        switch (n) {
            case 1:
                //while loop
                int i=1;
                while(i<=4){
                    System.out.println("while loop");
                    i++;
                }
                break;
            case 2:
                //do while loop
                int j=5;
                do{
                    System.out.println("hi"+j);
                    j++;
                }while(j<=4);
                break;
            case 3:
                //for loop
                int num[][]=new int[2][2];
                for(int k=0;k<2;k++){
                    for(int m=0;m<2;m++){
                        System.out.println(num[k][m]+" ");
                    }
                    System.out.println();
                }
        
            default:
                break;
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Scanner sc = new Scanner(System.in);
        // Variables,loops,Arrays
        // Variables which are primitive
        int a = 10; // 4bytes
        float b = 0; // 4bytes
        double c = 6.5; // 8bytes
        char d = 'A'; // 2bytes
        String s = "hello"; // Non Primitive
        Boolean bool = a > b;
        System.out.println(a + "\n" + b + "\n" + c + "\n" + d + "\n" + s + "\n" + bool);
        // calling non static
        Var o = new Var();
        o.non_static();
        // Arrays:-collection of similar datatype and it is a non-primitive datatype
       // Array(sc);

        int num[] = { 40, 30, 10, 65, 11 };
        int sum=0;
        int max=num[0];
        int min=num[0];
        for (int i = 0; i < num.length; i++) {
            sum += num[i];
            if(num[i]>max){
                max=num[i];
            }
            else if(num[i]<min){
                min=num[i];
            }
        }
        System.out.println(sum);
        System.out.println(max);
        System.out.println(min);
        //loops
        System.out.println("enter num from 1-3");
        int val=sc.nextInt();
        loops(val);
        sc.close();

    }
}
