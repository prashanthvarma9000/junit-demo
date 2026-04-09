package maven.Junit;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
@DisplayName("student service class test")
class StudentServiceTest {
    @DisplayName("test of get students")
	@Test
	@Disabled("this test getstudenttest is disable from testing ")
	public void getStudentTest() {
		StudentService studentservice = new StudentService();
		Student student = new Student(1, "prashanth");
		// studentservice.addStudent(student);
		List<Student> listofstudents = studentservice.getStudent();
		boolean actualresult = listofstudents.isEmpty();
		assertTrue(actualresult, "list should be empty");

	}

	@Test
	public void getStudentFailTest() {
		StudentService studentservice = new StudentService();
		Student student = new Student(1, "prashanth");
		studentservice.addStudent(student);
		List<Student> listostudents = studentservice.getStudent();
		boolean actualresult = listostudents.isEmpty();
		assertFalse(actualresult, "list should not be empty");

	}

	@Test
	public void studentGetById() {
		StudentService studentservice = new StudentService();
		// Student student = new Student(1, "prashanth");
		// studentservice.addStudent(student);
		Student actualobject = studentservice.getStudentById(1);
		assertNull(actualobject, "the list should be empty");

	}

	@Test
	public void studentGetByIdNotNull() {
		StudentService studentservice = new StudentService();
		Student student = new Student(1, "prashanth");
		studentservice.addStudent(student);
		Student actualobject = studentservice.getStudentById(1);
		assertNotNull(actualobject, "the list should not be empty");

	}

	@Test
	public void getStudentbyidusingAssertEquals() {
		StudentService studentservice = new StudentService();
		Student student = new Student(1, "prashanth");
		studentservice.addStudent(student);
		Student actualobject = studentservice.getStudentById(1);
		assertEquals(1, actualobject.getSid());
		assertEquals("prashanth", actualobject.getSname());

	}

	@Test
	public void getStudentbyidusingAssertNotEquals() {
		StudentService studentservice = new StudentService();
		Student student = new Student(1, "prashanth");
		studentservice.addStudent(student);
		Student actualobject = studentservice.getStudentById(1);
		assertNotEquals(2, actualobject.getSid());

	}

	@Test
	public void getStudentByNameUsingTestUsingAssertThrows() {
		StudentService studentservice = new StudentService();
		Student student = new Student(1, "prashanth");
		studentservice.addStudent(student);
		assertThrows(StudentNotFoundException.class, ()->studentservice.getStudentByName("prashanth"),"student not found exception thrown but it was not");

	}

}
