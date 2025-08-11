package sample;

public class Son1 extends Mom {
	public void education() {
		System.out.println("IT");
	}
	public static void main(String[]args) {
		Son1 obj=new Son1();
		obj.education();
		obj.money();
	}

}
