package Client.Dto;

import Client.Enum.Status;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponse {

    private Long employeeId;
    private String fullname;
    private LocalDate birthDay;
    private String employeeCode;
    private String email;
    private String positionName;
    private Long managerId;
    private String cccd;
    private Status status;
    private Long userId;

}