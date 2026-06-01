package hellospringboot.session09.service;

import hellospringboot.session09.dto.EmployeeCreateDTO;
import hellospringboot.session09.entity.Department;
import hellospringboot.session09.entity.Employee;
import hellospringboot.session09.exception.DuplicateResourceException;
import hellospringboot.session09.exception.ResourceNotFoundException;
import hellospringboot.session09.repository.DepartmentRepository;
import hellospringboot.session09.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl
        implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final DepartmentRepository departmentRepository;

    @Override
    public void createEmployee(
            EmployeeCreateDTO dto
    ) {

        Department department =
                departmentRepository.findById(
                                dto.getDepartmentId()
                        )
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Không tìm thấy phòng ban"
                                )
                        );

        if (
                employeeRepository.existsByEmail(
                        dto.getEmail()
                )
        ) {
            throw new DuplicateResourceException(
                    "Email đã tồn tại trong hệ thống"
            );
        }

        Employee employee =
                Employee.builder()
                        .fullName(dto.getFullName())
                        .email(dto.getEmail())
                        .phone(dto.getPhone())
                        .salary(dto.getSalary())
                        .department(department)
                        .build();

        employeeRepository.save(employee);
    }
}