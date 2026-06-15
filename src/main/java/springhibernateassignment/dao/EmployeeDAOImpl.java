package springhibernateassignment.dao;
import springhibernateassignment.entity.Employee;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {
    @Autowired
    private SessionFactory sessionFactory;

    private Session currentSession() { 
    	return sessionFactory.getCurrentSession();
    	}

    @Override 
    public void saveEmployee(Employee emp) { 
    	currentSession().persist(emp);
    	}
    
    @Override
    public List<Employee> getAllEmployees() { 
    	return currentSession().createQuery("from Employee", Employee.class).getResultList();
    	}
    
    @Override 
    public Employee findEmployeeById(int id) { 
    	return currentSession().get(Employee.class, id);
    	}
    
    @Override 
    public void updateEmployee(Employee emp) { 
    	currentSession().merge(emp);
    	}
    
    @Override
    public void deleteEmployee(int id) {
        Employee emp = findEmployeeById(id);
        if (emp != null) {
        	currentSession().remove(emp);
        }
    }
}