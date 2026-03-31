package Client.Dto;

import Client.Entity.Employee;
import Client.Entity.User;
import Client.Enum.Status;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRequest {

    private String fullname;
    private LocalDate birthDay;
    private String employeeCode;
    private String email;
    private Long postionId;
    private Long managerId;
    private String cccd;
    private Status status;
    private Long userId;
}