package maven.Junit;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
	
	private List<Student> students = new ArrayList<Student>();
	
	public List<Student> getStudent(){
		return students;
	}
	public void addStudent(Student student) {
		 students.add(student);
	}
	
	public Student getStudentById(int studentid) {

	    for (int i = 0; i < students.size(); i++) {
	        Student s = students.get(i);

	        if (s.getSid() == studentid) {
	            return s;
	        }
	    }

	    return null; // if not found
	}
	
	public Student getStudentByName(String name) {

	    for (int i = 0; i < students.size(); i++) {
	        Student s = students.get(i);

	        if (s.getSname().equals(name)) {
	            return s;
	        }
	    }

	     throw new StudentNotFoundException("Student not found with name: " + name); // if not found
	}
	

}
