package oopsdemo4;
//Program to understand concept of Interface

public interface Shape {
//implicitly public,static and final - constant
	  public String LABEL="Shape";
	     
	    //interface methods are implicitly abstract and public
	    void draw();
	     
	   public abstract double getArea();
}
