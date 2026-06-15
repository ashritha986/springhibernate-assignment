package springhibernateassignment.dao;
import springhibernateassignment.entity.Employee;
import java.util.List;

public interface EmployeeDAO {
    void saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee findEmployeeById(int employeeId);
    void updateEmployee(Employee employee);
    void deleteEmployee(int employeeId);
}