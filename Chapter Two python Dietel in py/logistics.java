public class logistics{

    public static void main(String[]args){

System.out.print(int Logistics(50));
}


public static int Logistics(int number){
    int result = 0;
        if(number < 50)
            result = (number * 160) + 5000;
        return result;

         if(number > 50 && number <= 59)
            result = (number * 200) + 5000;
        return result;


         if(number > 59 && number <= 69)
            result = (number * 250) + 5000;
        return result;


        if(number >= 70)
            result = (number * 500) + 5000;
        return result;
    }





}
}
