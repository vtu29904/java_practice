import java.io.*;
import java.util.*;

public class TheClockSystem {

    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int x=sc.nextInt();
       int y=sc.nextInt();
       int product=x*y;
       int result=product%12;
       if(result==0){
        result=12;
       }
       System.out.print(result);
    }
}
