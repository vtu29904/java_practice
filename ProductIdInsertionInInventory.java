import java.io.*;
import java.util.*;

public class ProductIdInsertionInInventory{
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;     
        }
    }
    Node head;
    void insertatend(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
    void display(){
        if(head==null){
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ProductIdInsertionInInventory list=new ProductIdInsertionInInventory();
        for(int i=0;i<n;i++){
            int d=sc.nextInt();
            list.insertatend(d);
        }
        list.display();
    }
}
