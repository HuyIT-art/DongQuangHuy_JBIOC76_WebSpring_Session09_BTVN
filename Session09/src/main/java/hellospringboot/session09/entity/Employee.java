package hellospringboot.session09.entity;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Table;
@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private Long salary;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}