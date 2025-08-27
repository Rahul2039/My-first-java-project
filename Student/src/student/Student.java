package student;

public class Student {
	public int Roll_Number;
	String Name;
	protected String Department;
	char Section;
	int No_of_hours;
	static String College_Name="KIET";
	
//	Default constructor
	
	public Student(int Roll_Number,String Name,String Department,char Section) {
		this.Roll_Number=Roll_Number;
		this.Name=Name;
		this.Department=Department;
		this.Section=Section;
	}
	
	public Student() {
		this.Roll_Number=3;
		this.Name="Unknown";
		this.Department="AI";
		this.Section='C';
	}
	
	public void studying(int No_of_hours) {
		System.out.println("The Student isstudying for " + No_of_hours);
		
		
	}
	public void playing() {
		System.out.println("Student is Playing");
		
	}
	public void displayInfo() {
		System.out.println("The name of the student is " + "The college name is " + College_Name);
	}
	public static void main(String[] arg) {
		Student student1 = new Student(191,"Rahul","AI",'C');
		Student student2 = new Student(); //default constructor
		student1.displayInfo();
		student1.studying(5);
		student1.playing();
		student2.displayInfo();
		Student.College_Name="IIT";
		student1.displayInfo();
		
		
	}
}
