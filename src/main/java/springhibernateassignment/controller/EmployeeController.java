package springhibernateassignment.controller;
import springhibernateassignment.entity.Employee;
import springhibernateassignment.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired private EmployeeService employeeService;

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("editMode", false);
        return "employee-form";
    }

    @PostMapping("/save")
    public String saveOrUpdate(@ModelAttribute("employee") Employee emp, @RequestParam("editMode") boolean editMode) {
        if (editMode) employeeService.updateEmployee(emp);
        else employeeService.saveEmployee(emp);
        return "redirect:/employee/list";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employee-list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") int id, Model model) {
        model.addAttribute("employee", employeeService.findEmployeeById(id));
        model.addAttribute("editMode", true);
        return "employee-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employee/list";
    }
}