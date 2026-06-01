package hellospringboot.session09.service;

import hellospringboot.session09.dto.DepartmentDTO;
import hellospringboot.session09.entity.Department;
import hellospringboot.session09.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl
        implements DepartmentService {

    private final DepartmentRepository repository;

    @Override
    public void createDepartment(
            DepartmentDTO dto
    ) {

        Department department =
                Department.builder()
                        .name(dto.getName())
                        .description(dto.getDescription())
                        .build();

        repository.save(department);
    }
}
