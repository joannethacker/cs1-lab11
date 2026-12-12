/**
 * Title: The Course Class
 * 
 * Description: This class extends the Course class from Lab 10. [Add more here] *
 * @author [your name here]
 *
 */
public class Course 
{
	//instance variables
	private Student[] students;
	private int numStudents;

	/**
	 * Name: Default constructor
	 * Description: Creates storage for at most 30 students and sets the number of
	 * students in the course to 0.
	 */
	public Course()
	{
		// allocate memory for 30 Students
		this.students = new Student[30];
		// Set the student counter to 0
		numStudents = 0;
	}

	/**
	 * Name: getNumStudents
	 * Description: Returns the number of students currently in the course.
	 * @return numStudents
	 */

	public int getNumStudents()
	{
		return numStudents;
	}

	/**
	 * Name: toString method 
	 * Description: Returns a String representing the state of the Course.
	 * @return a reference to a string containing all the students in
	 * the course
	 */
	public String toString()
	{
		// create a base empty string
		String str = new String();

		for(int i = 0; i < numStudents; i++)
		{
			// for all students, concatenate each student's toString String onto the base string
			str += students[i].toString() + " \n";
		}
		// return the base string
		return str;
	}
	
}

