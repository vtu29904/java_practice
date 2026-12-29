import java.io.*;
import java.util.*;

public class SentenceReversed{

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String word="";
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(ch!=' '){
                word=ch+word;
            }else{
                System.out.print(word+" ");
                word="";
            }
        }
        System.out.print(word+" ");
    }
}
