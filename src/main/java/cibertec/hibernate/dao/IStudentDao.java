package cibertec.hibernate.dao;

import java.util.List;

import cibertec.hibernate.model.Student;

public interface IStudentDao {

	void saveStudent(Student student);

	void updateStudent(Student student);

	Student getStudentById(long id);

	List<Student> getAllStudents(long id);

	void deleteStudent(long id);

}