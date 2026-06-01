package hellospringboot.session09.controller;

import hellospringboot.session09.dto.ApiResponse;
import hellospringboot.session09.dto.DepartmentDTO;
import hellospringboot.session09.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>>
    createDepartment(
            @Valid
            @RequestBody
            DepartmentDTO dto
    ) {

        departmentService.createDepartment(dto);

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .status("SUCCESS")
                        .message("Tạo phòng ban thành công")
                        .data(null)
                        .build();

        return ResponseEntity.ok(response);
    }
}
