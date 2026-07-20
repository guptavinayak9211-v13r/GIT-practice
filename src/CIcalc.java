import java.util.Scanner;

public class CIcalc{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double principal ;
    double rate ;
    int years;
    int numofcomound;
    double amount;
    System.out.println("enter the principal amount:-");
    principal = sc.nextDouble();
    System.out.println("Enter the rate of interest :-");
    rate = sc.nextDouble() / 100 ;
    System.out.println("Enter the frequenct of compound");
    numofcomound = sc.nextInt();
    System.out.println("for how many years");
    years = sc.nextInt();
   amount = principal * Math.pow(1 + rate / numofcomound , numofcomound*years);

    System.out.println( "the in hand amount will be:-> "+ amount);

     sc.close();
    }

}
