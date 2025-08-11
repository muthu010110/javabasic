package sample;

public class Kotak implements Banks{
	public void salary() {
		System.out.println("salary acc");
	}
	public void current() {
		System.out.println("current acc");
	}
	

	public static void main(String[] args) {
		Kotak obj=new Kotak();
		obj.current();
		obj.salary();

	}

}
