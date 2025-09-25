package cibertec.hibernate.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import cibertec.hibernate.model.Student;
import cibertec.hibernate.util.HibernateUtil;

public class StudentDao implements IStudentDao {

	//SaveStudent
		//getaallStudent
		//getStudentbyid
		//UpdateStudent
		//DeleteStudent
		
		 @Override
		public void saveStudent(Student student) {
		        Transaction transaction = null;
		        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		            // start a transaction
		            transaction = session.beginTransaction();
		            // save the student object
		            session.save(student);
		            // commit transaction
		            transaction.commit();
		        } catch (Exception e) {
		            if (transaction != null) {
		                transaction.rollback();
		            }
		            e.printStackTrace();
		        }
		    }
		 
		 @Override
		public void updateStudent(Student student) {
		        Transaction transaction = null;
		        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		            // start a transaction
		            transaction = session.beginTransaction();
		            // save the student object
		            session.saveOrUpdate(student);
		            // commit transaction
		            transaction.commit();
		        } catch (Exception e) {
		            if (transaction != null) {
		                transaction.rollback();
		            }
		            e.printStackTrace();
		        }
		    }
		 
		 @Override
		public Student getStudentById(long id) {
		        Transaction transaction = null;
		        Student student = null;
		        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		            // start a transaction
		            transaction = session.beginTransaction();
		            // get the student object
		            student= session.get(Student.class,id);
		            // commit transaction
		            transaction.commit();
		        } catch (Exception e) {
		            if (transaction != null) {
		                transaction.rollback();
		            }
		            e.printStackTrace();
		        }
		        
		        return student;
		    }
		 
		 @Override
		@SuppressWarnings("unchecked")
		public List<Student> getAllStudents(long id) {
		        Transaction transaction = null;
		        List<Student> students=null;

		        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		            // start a transaction
		            transaction = session.beginTransaction();
		            // get students
		            students= session.createQuery("from Student").list();
		            // commit transaction
		            transaction.commit();
		        } catch (Exception e) {
		            if (transaction != null) {
		                transaction.rollback();
		            }
		            e.printStackTrace();
		        }
		        
		        return students;
		    }
		 
		 @Override
		public void deleteStudent(long id) {
		        Transaction transaction = null;
		        Student student = null;
		        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
		            // start a transaction
		            transaction = session.beginTransaction();
		            // get the student object
		            student= session.get(Student.class,id);
		            session.delete(student);
		            // commit transaction
		            transaction.commit();
		        } catch (Exception e) {
		            if (transaction != null) {
		                transaction.rollback();
		            }
		            e.printStackTrace();
		        }
		      
		    }
}
