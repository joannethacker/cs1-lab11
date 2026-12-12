/**
 * Title: The Course Class
 * 
 * Description: This class models a Course and is capable of storing references 
 * to Student objects. Students can be inserted in the course and the number of students
 * in the course can be determined. The average for a given exam can be calculated, the 
 * position of the Student with the lowest score for a given exam can be determined and 
 * the students at a given position can be returned.
 *
 * @author CSC 120 instructor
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
	 * Name: insertStudent
	 * Description: Adds a student to the course if there's room.  If the course is full, 
	 * it doesn't do anything.
	 * @param theStudent - a reference to the student to be added 
	 */
	public void insertStudent(Student theStudent)
	{
		// check if there's space for another student
		if(numStudents < students.length)
		{
			// insert the new student reference to the right of the other references
			students[numStudents] = theStudent;
			// increment the student counter
			numStudents++;
		}

	}
	
	/**
	 * Name: addStudentAtAnyPosition
	 * Description: Adds a student to the course at the position specified if there's room.  
	 * If the course is full, it doesn't do anything.
	 * @param theStudent - a reference to the student to be added 
	 * @param pos - the index where the student should be added
	 */
	public void addStudentAtAnyPosition(Student theStudent, int pos) {
		
		// check if there's space for another student
		if(numStudents < students.length) {
			// check if pos is in a valid index
			if(pos < 0 || pos > numStudents)
				// if pos is not valid, set it to the right of the other references
				pos = numStudents;
			else {
				// starting at the right, shift each reference one index right
				// stop just one past pos
				for(int i = numStudents; i > pos; i--)
					students[i] = students[i - 1];
			}
			// put the new student reference at pos
			students[pos] = theStudent;
			// increment the number of students
			numStudents++;
		}
	}

	/**
	 * Name: calcExamAverage
	 * Description: Calculates the average for a particular exam.
	 * @param num - the exam number to calculate the average for
	 * @return the average for the specified exam
	 */
	public double calcExamAverage(int num)
	{
		double[] grades;
		double sum = 0;
		double avg = 0;
		
		// check that the exam number is valid (1 - 4)
		if ((num >= 1) && (num <= 4))
		{
			// for each student, extract the exam grade and add it to the sum
			for( int i = 0; i < numStudents; i++)
			{
				grades = students[i].getExams();
				sum += grades[num - 1];
			}
			// calculate the average and return
			avg = sum / numStudents;
			return avg;
		}
		else
			// if the exam number was invalid, return -1.0
			return -1.0;

	}

	/**
	 * Name: findLowestExam
	 * Description: Determines the index of the student with the lowest score for a 
	 * particular exam. 
	 * 
	 * @param num - an integer representing the exam number to find the lowest 
	 * exam score for 
	 * @return the index of the student with the lowest exam score for the 
	 * specified exam
	 */
	public int findLowestExam(int num)
	{
		// assume the first student has the lowest exam grade
		int lowest = 0;
		// find the total number of grades in the exams array
		int numGrades = students[0].getExams().length;
		// check if num is valid (between 1 and number of grades)
		if(num > 0 && num <= numGrades)
		{
			for(int i = 0; i < numStudents; i++)
			{
				// for all students, compare if the exam is lower than the lowest
				if (students[i].getExams()[num - 1] < students[lowest].getExams()[num - 1])
					// if it is lower, then the new lowest is i
					lowest = i;
			}
			// after comparing all exams, return the index of the lowest
			return lowest;
		}
		else
			// if num was not valid, return -1
			return -1;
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

