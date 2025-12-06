import java.util.Scanner;

public class Ques6_7trial{
    public static void main(String[]args){
     final int CONSTANT = 11; //you must put the data type after the final
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter a an integer");
    int input = scanner.nextInt();


if(input % 2 == 0 || CONSTANT % 2 == 0)
System.out.println ("one or both is an even number");

else System.out.println ("none is an even number");

if(input % 2 == 0 || CONSTANT % 2 == 0)
System.out.println ("even numbers");

else System.out.println ("both are false");

}
}
