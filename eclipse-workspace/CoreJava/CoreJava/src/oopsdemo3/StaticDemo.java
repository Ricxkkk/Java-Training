package oopsdemo3;
class Count 
{
	private static int cnt;  //static variable
	private int a;   //instance variable
	
	Count(){
		cnt++;
		a=100;
		
	}
	//static method - It can use only static variables
	
	public static void display() {
		System.out.println("The Numbe rof objects created : "+cnt);
	//a=a+10  //a is an Instance variable cannot be used on Static variable	
	}
	
	 public void print(){
	        System.out.println("Instance Method Variable : "+a);
	    }
}
public class StaticDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Count c1 =new Count();
     Count c2 =new Count();
     Count c3 =new Count();
     Count c4 =new Count();
     
      c1.print(); //Invokes Instance Methods
      
      Count.display();  //Invokes Static Methods
    		 
	}

}
