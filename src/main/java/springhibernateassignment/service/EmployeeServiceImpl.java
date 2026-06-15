package springhibernateassignment.service;
import springhibernateassignment.dao.EmployeeDAO;
import springhibernateassignment.entity.Employee;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired private EmployeeDAO employeeDAO;

    @Override
    @Transactional 
    public void saveEmployee(Employee e) { 
    	employeeDAO.saveEmployee(e);
    	}
    
    @Override 
    @Transactional
    public List<Employee> getAllEmployees() {
    	return employeeDAO.getAllEmployees();
    	}
    
    @Override
    @Transactional 
    public Employee findEmployeeById(int id) {
    	return employeeDAO.findEmployeeById(id);
    	}
    
    @Override
    @Transactional
    public void updateEmployee(Employee e) {
    	employeeDAO.updateEmployee(e); 
    	}
    
    @Override
    @Transactional
    public void deleteEmployee(int id) {
    	employeeDAO.deleteEmployee(id); 
    	}
}