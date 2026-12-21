package StringCLasses;

public class Student {

	String Name;
	int Sid;
	String Course;
	
	public Student(String Name, int Sid, String Course)
	{
		this.Name = Name;
		this.Sid = Sid;
		this.Course = Course;
	}
	
//	Your overridden toString() method returns the Student object's details instead of the default object representation.
	
	@Override
	public String toString()
	{
		return "Student Name " + Name + "\nStudent Id: " + Sid + "\nCourse: " + Course;
	}
	
//	Remember: The toString() method belongs to the Object class, and every Java class inherits it. You override it to display meaningful object information.
	
	public static void main(String[] args)
	{
		Student s1 = new Student("Vineet",3,"Engineer");
		System.out.println(s1);                                // StringCLasses.Student@372f7a8d
	}
}
