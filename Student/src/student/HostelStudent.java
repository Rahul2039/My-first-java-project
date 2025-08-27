package student;

public class HostelStudent extends RegularStudent {
	String hostal_name;
	public HostelStudent(int Roll_Number, String Name, String Department, char Section, int attend_per, String class_room, String hostal_name) {
		super(Roll_Number, Name, Department, Section, attend_per, class_room);
		this.attend_per = attend_per;
		this.class_room = class_room;
	}
	
	public void payFee(){
		super.payFee();
	}
}
