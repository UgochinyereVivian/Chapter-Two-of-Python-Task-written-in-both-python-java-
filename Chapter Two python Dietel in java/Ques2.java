import java.util.Scanner;

public class Ques2{
    public static void main(String[]args){
    int name = 78;
    Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an integer rating between 1 to 10");
        int input = scanner.nextInt();

//Type Casting - here unlike python you cant type cast string ("78") to int.
    float convert = (float)name;
    System.out.println(convert);

}
}
