package sample;

public class Students {
	public void stud(String name) {
		System.out.println(name);
		
	}
	public void stud(int age) {
		System.out.println(age);
	}
	public void stud(boolean isactive) {
		System.out.println(isactive);
	}
	

	public static void main(String[]args) {
		Students obj=new Students();
		obj.stud(21);
		obj.stud(true);
		obj.stud("muthu");
	}

}
