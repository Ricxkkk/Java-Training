package exceptiondemo;


/* Java program for General Exception Handling */
public class ArrayTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] languages = {"C","C++","Java","Perl","Python"};

        try {
            for (int i = 0; i <languages.length; i++) {
            System.out.println(languages[i]);
                }
            }
        catch (Exception e){
            e.printStackTrace(); // Method it will give all the information about the exception -> (name,description,file name & line number of exception)
        }
        finally {
            System.out.println("In Finally Block");
        }
	}

}
