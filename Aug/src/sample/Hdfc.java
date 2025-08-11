package sample;

public class Hdfc extends Bank{
	public void current() {
		System.out.println("current acc");
	}
	public void salary() {
		System.out.println("salary acc");
	}

	public static void main(String[] args) {
		Hdfc obj=new Hdfc();
		obj.current();
		obj.salary();
		obj.savings();
	}

}
