import java.util.Scanner;

public class Ques6_7{
    public static void main(String[]args){
    final CONSTANT = 1024;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter a sn integer");
    int input = scanner.nextInt();

if(input % 2 == 0){
       System.out.print(input + "Enter an even number");
else  System.out.print(input + "Enter an odd number");

if(CONSTANT % 4 == 0){
       System.out.print(CONSTANT + "Enter an even number");
else  System.out.print(CONSTANT + "Enter an odd number");
}

}
}
