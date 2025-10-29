//: FIND THE FACTORIAL OF A NUMBER ENTERED BY THE USER.



import java.util.Scanner;
       
       public class FactorialNumber{
              public static void main(String [] args){

                     Scanner input = new Scanner(System.in);

                     System.out.print("Enter a number: ");
                     int number = input.nextInt();

                     int factorial = number;
             
                     for(int count=2; count<=number;  count++){
                        factorial *= number;
                     }
                     System.out.println("Factorial: " + factorial);
                   }
                 }