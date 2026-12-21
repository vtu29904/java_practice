import java.io.*;
import java.util.*;

public class checkPassword {
    static int checkPassword(String s,int n){
        if(n<4){
            return 0;
        }
        if(s.charAt(0)>='0' && s.charAt(0)<='9'){
            return 0;
        }
        boolean digit=false;
        boolean upper=false;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
        if(ch>='0' && ch<='9'){
            digit=true;
        }
        if(ch>='A' && ch<='Z'){
            upper=true;
        }
        if(ch==' ' || ch=='/'){
            return 0;
        }
    }
    if(digit && upper){
        return 1;
    }
    return 0;
}

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int result=checkPassword(s,s.length());
        System.out.println(result);
    }
}
   
