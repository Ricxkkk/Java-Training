package oopsdemo1;
//Program to add 2 complex numbers- Real & Imaginary part
public class Complex {

	private double real;
	private double imaginary;
	
		// Generate Constructor using fields
    public Complex(double real,double imaginary) { //parameterized constructor
    	this.real = real;
    	this.imaginary =imaginary;
		
	}
    @SuppressWarnings("unused") public void add(Complex obj)  //method which accepts object as an argument
		// TODO Auto-generated method stub
    {
    	//c1.real+=c2.real
    	this.real+=obj.real;
    	this.imaginary+=obj.imaginary;
	}
    public void display()
   	{
   		System.out.println("r"+this.real+" + i"+this.imaginary);
   	}
}
