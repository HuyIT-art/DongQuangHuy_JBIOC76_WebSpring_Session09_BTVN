package hellospringboot.session09.repository;

import hellospringboot.session09.entity.Department;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository
        extends JpaRepository<Department, Long> {
    void save(Department department);

    Optional<Object> findById(@NotNull(
            message = "Phòng ban không được để trống"
    ) Long departmentId);
}