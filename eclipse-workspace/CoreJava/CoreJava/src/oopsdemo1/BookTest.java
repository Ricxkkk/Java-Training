package oopsdemo1;

import java.util.Scanner;

public class BookTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Book b1 = new Book();
        
        b1.setBookId(101);
        b1.setBookName("Programming in C");
        b1.setPrice(500);
        b1.setPublisher("Prime Books");
        
        //invoke getter methods --output
        System.out.println("************ Book Details *************");
        b1.display();
        System.out.println(b1.getBookId()+" "+b1.getBookName()+" "+b1.getPrice()+" "+b1.getPublisher());
        
        System.out.println("Discounted Price of Book :"+b1.discountPrice());
        
        System.out.println(b1);   //invokes toString() method of instance class
        
        
        Book b2 = new Book();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Book Id, Name, Price & Publisher :");
        b2.setBookId(sc.nextInt());
        sc.nextLine();
        b2.setBookName(sc.nextLine());
        b2.setPrice(sc.nextFloat());
        sc.nextLine();
        b2.setPublisher(sc.nextLine());
        sc.close();
        
        b2.display();
        System.out.println("************** Book Details *************");
        System.out.println("Book Id                       :"+b2.getBookId());
        System.out.println("Book Name                     :"+b2.getBookName());
        System.out.println("Book Price                    :"+b2.getPrice());
        System.out.println("Book Publisher                :"+b2.getPublisher());
        System.out.println("Discounted Price of Book      :"+b2.discountPrice());
        System.out.println("----------------------------------------------------------");
        
        System.out.println(b2);  //invokes toString() method of the instance class
        
        }

}
