import java.util.Scanner;

public class Ques6_7{
    public static void main(String[]args){
     final int CONSTANT = 1024; //you must put the data tye
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter a an integer");
    int input = scanner.nextInt();

if(input % 2 == 0)
       System.out.println (input + " Enter an even number");
else  System.out.println (input + " Enter an odd number");

if(CONSTANT % 4 == 0)
       System.out.print(CONSTANT + " is a multiple of" + 4);
else  System.out.print(CONSTANT + " is not a multiple of 4");


}
}
