package hellospringboot.session09.service;

import hellospringboot.session09.dto.EmployeeCreateDTO;

public interface EmployeeService {

    void createEmployee(
            EmployeeCreateDTO dto
    );
}