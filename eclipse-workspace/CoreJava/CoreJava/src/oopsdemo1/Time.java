package oopsdemo1;


/*Java program to perform addition of 2 Times
 * t1 --> 12 : 45 :55 
 * t2 --> 10 : 30 :30
 *        23    16 :25
 * 
 * t1 + t2
 *   if sec> 60 .. mins should be incremented by 1 & sec -60,,
 *   if min> 60  ... hrs should be incremented by 1 & min -60
 */   
public class Time {

	private int hrs, min, sec;
	
	public Time(int hrs,int min, int sec) {
		this.hrs = hrs;
		this.min = min;
		this.sec = sec;
	 }
	public Time add(Time t)
	{
		int s = this.sec + t.sec;
		int m = this.min + t.min;
		int h = this.hrs + t.hrs;
		
		if(s>=60) {
			s = s-60;
			m = m+1;
		}
		
		if(m>=60 ) {
			h = h+1;
			m = m-60;
		}
		
		return new Time(h,m,s);
		
	}
	public void display()
	{
		System.out.println(hrs+" : "+min+" : "+sec);
	}
}
