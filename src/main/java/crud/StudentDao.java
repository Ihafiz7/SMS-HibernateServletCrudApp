
package crud;

import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentDao {
    public void addStudent(Student student){
        Transaction transaction = null;
        try {
            Session session = HibernateUtill.getSESSION_FACTORY().openSession();
            transaction = session.beginTransaction();
            session.save(student);
            transaction.commit();
        } catch (HibernateException e) {
            System.out.println("Can't add student." + e);
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }
    
    public List<Student> getAllStudent(){
        try(Session session = HibernateUtill.getSESSION_FACTORY().openSession()){
            return session.createQuery("from Student",Student.class).list();
        }
    } 
    
    public void updateStudent(Student student){
        Transaction transaction = null;
        try(Session session = HibernateUtill.getSESSION_FACTORY().openSession()){
            transaction = session.beginTransaction();
            session.update(student);
            transaction.commit();
        }catch(HibernateException e){
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Failed to Upadate" + e);
        }
    }
    
    public void deleteStudent(long id){
        Transaction transaction = null;
        try {
            Session session = HibernateUtill.getSESSION_FACTORY().openSession();
            transaction = session.beginTransaction();
            Student student = session.get(Student.class, id);
            if(student != null){
                session.delete(student);
            }
            transaction.commit();
        } catch (HibernateException e) {
            if(transaction != null){
                transaction.rollback();
            }
        }
    }
    
    public Student getStudentById(long id){
        Transaction transaction = null;
        try {
            Session session = HibernateUtill.getSESSION_FACTORY().openSession();
            transaction = session.beginTransaction();
            return session.get(Student.class, id);
        } catch (HibernateException e) {
            System.out.println("Can't find student "+e);
        }
        return null;
    }
}
