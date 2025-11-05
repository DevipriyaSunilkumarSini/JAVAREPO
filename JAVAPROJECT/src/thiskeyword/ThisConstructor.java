package thiskeyword;

public class ThisConstructor {

	public static void main(String[] args) {
		ThisConstructor obj= new ThisConstructor();
		
		// TODO Auto-generated method stub

	}
	ThisConstructor(){
		this(10);// this keyword should be declared in the first line of the constructors
		System.out.println("first constructors");
		
	}
	ThisConstructor(int a){
		System.out.println(a);
	}
	

}
