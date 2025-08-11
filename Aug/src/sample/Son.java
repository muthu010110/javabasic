package sample;

public class Son extends Father {
	public void name() {
		System.out.println("muthu");	
		}
	public void age() {
		System.out.println("21");
	}
	public static void main(String[]args) {
		Son obj=new Son();
		obj.age();
		obj.bussiness();
		obj.name();
		obj.property();
		
	}
}
