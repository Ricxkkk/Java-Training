package java8features;

@FunctionalInterface
interface MyFI
{
	public String sayHello();  //by Default abstract
	//public String sayHello1();
}
public class LambdaDemo1 {

	public static void main(String[] args) {

		MyFI msg = () -> {return "Hello World";};   //lambda expression
		MyFI msg1 = () -> {return "Java 8 Features";};
		MyFI msg2 = () -> {return "Coforge";};
		MyFI msg3 = () -> {return "Coforge"+" "+"Technologies";};
		
		System.out.println(msg.sayHello());
		System.out.println(msg1.sayHello());
		System.out.println(msg2.sayHello());
		System.out.println(msg3.sayHello());
	}

}
