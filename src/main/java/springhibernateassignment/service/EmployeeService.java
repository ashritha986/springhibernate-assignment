package springhibernateassignment.service;
import springhibernateassignment.entity.Employee;
import java.util.List;

public interface EmployeeService {
	
    void saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee findEmployeeById(int employeeId);
    void updateEmployee(Employee employee);
    void deleteEmployee(int employeeId);
    
}