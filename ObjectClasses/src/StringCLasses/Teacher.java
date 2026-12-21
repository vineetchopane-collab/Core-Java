package StringCLasses;

public class Teacher {

	String TeacherName;
	String Subject;
	long Salary;
	
	public Teacher(String TeacherName, String Subject, long Salary)
	{
		super();
		this.TeacherName = TeacherName;
		this.Subject = Subject;
		this.Salary = Salary;
	}
	
	@Override
	public String toString()
	{
		return "TeacherName" + TeacherName + "Subject " + Subject + "Salary " + Salary; 
	}
	
	public static void main(String[] args)
	{
		Teacher T1 = new Teacher("Jayashri","Maths",50000L);
		System.out.println(T1);
	}
	
}

// It is no arguement method available inside Object class, which is responsible to return the reference or address 
// of the object in string format


