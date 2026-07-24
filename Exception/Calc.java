package Exception;

import java.util.Scanner;

class ValueNotAcceptedException extends Exception {
    public ValueNotAcceptedException(String message) {
        super(message);
    }
}

public class Calc {
    public static void main(String[] args) throws ValueNotAcceptedException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select operation(1=add, 2=subtract, 3=multipy and 4=divide): ");
        int n = sc.nextInt();
        System.out.println("enter two number to be operated(0-50): ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a > 50 || b > 50) {
            throw new ValueNotAcceptedException("value is greater than 50");
            
        } else {
            switch (n) {
                case 1:
                    int sum = a + b;
                    System.out.println("sum: " + sum);
                    break;
                case 2:
                    int val = a - b;
                    System.out.println("sub: " + val);
                    break;
                case 3:
                    int multi = a * b;
                    System.out.println("Multiplication: " + multi);
                    break;
                case 4:
                    try {
                        int div = a / b;
                        System.out.println("div: " + div);
                        break;
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    System.out.println("wrong input");
                    break;
            }
        }
        sc.close();
    }
}
