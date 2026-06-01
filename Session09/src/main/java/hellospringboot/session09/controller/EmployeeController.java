package hellospringboot.session09.controller;

import hellospringboot.session09.dto.ApiResponse;
import hellospringboot.session09.dto.EmployeeCreateDTO;
import hellospringboot.session09.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>>
    createEmployee(
            @Valid
            @RequestBody
            EmployeeCreateDTO dto
    ) {

        employeeService.createEmployee(dto);

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .status("SUCCESS")
                        .message(
                                "Thêm nhân viên thành công"
                        )
                        .data(null)
                        .build();

        return ResponseEntity.ok(response);
    }
}
