package cibertec.hibernate;

import java.util.List;

import cibertec.hibernate.dao.IStudentDao;
import cibertec.hibernate.dao.StudentDao;
import cibertec.hibernate.model.Student;



public class App {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		IStudentDao studentDao = new StudentDao();
        Student student = new Student("Juan", "Fernández", "juanfernandez@hotmail.com");
        studentDao.saveStudent(student);
        
        student.setFirstName("Gustavo");
        studentDao.updateStudent(student);
        
        Student student2 = studentDao.getStudentById(student.getId());
        
        List <Student> students = studentDao.getAllStudents(0);
        
        students.forEach(student1 -> System.out.println(student1.getId()));
        
       // studentDao.deleteStudent(student.getId());
        
        
	}

}
