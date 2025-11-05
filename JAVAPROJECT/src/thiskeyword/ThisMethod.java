package thiskeyword;

public class ThisMethod {

	public static void main(String[] args) {
		ThisMethod obj= new ThisMethod();
		obj.display();
		
		// TODO Auto-generated method stub

	}
	public void display() {
		System.out.println("Instance method");
	this.print(1);
	
	
	}
	public void print( int a) {
		System.out.println(a);
	}

}
