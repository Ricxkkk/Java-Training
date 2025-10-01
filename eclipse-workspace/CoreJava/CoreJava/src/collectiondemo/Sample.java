package collectiondemo;

public class Sample<T> {   //Parameterized Class /generic Class/ generic T-type

	private T data;  // generic variable declaration
	Sample(T data) {
		this.data = data;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	
}
