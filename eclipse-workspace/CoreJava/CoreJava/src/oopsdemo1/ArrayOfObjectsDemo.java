package oopsdemo1;

public class ArrayOfObjectsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     //create array of faculty objects
		Faculty[] obj = new Faculty[5];
		
		//Initialize faculty object
		for(int i=0; i<5; i++) 
		{
			obj[5] = new Faculty();
		}
		
		//assign data to Faculty objects
		obj[0].setData(100, "James");
		obj[1].setData(101, "Gavin");
		obj[2].setData(102, "Navin");
		obj[3].setData(103, "Marry");
		obj[4].setData(104, "Roded");
		
		//display Faculty Object Data
		System.out.println("*************** Faculty Details ****************");
		for(int i=0; i<5; i++)
		{
			obj[i].showData();
		}
		System.out.println("*************************************************");
	}

}
