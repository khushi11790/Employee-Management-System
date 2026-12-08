package org.example.employee_management_system.service;

import org.example.employee_management_system.model.Employee;
import java.util.List;
import org.springframework.data.domain.Page;

public interface EmployeeService {
    List<Employee> getAllEmployees();
    void saveEmployee(Employee employee);
    Employee getEmployeeById(long id);
    void deleteEmployeeById(long Id);
    Page<Employee> findPaginated(int pageNo,int pageSize,String sortField,String sortDirection);
}
