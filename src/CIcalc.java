
import java.io.*;

public class CIcalc{
    public static void main(String[] args) throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    double principal ;
    double rate ;
    int years;
    int numofcomound;
    double amount;
    System.out.println("enter the principal amount:-");
    principal = Double.parseDouble(br.readLine());
    System.out.println("Enter the rate of interest :-");
    rate = Double.parseDouble(br.readLine())/ 100 ;
    System.out.println("Enter the frequenct of compound");
    numofcomound = Integer.parseInt(br.readLine());
    System.out.println("for how many years");
    years = Integer.parseInt(br.readLine());

   amount = principal * Math.pow(1 + rate / numofcomound , numofcomound*years);

    System.out.println( "the in hand amount will be:-> "+ amount);

     br.close();
    }

}
