package Client.Mapper;

import Client.Dto.EmployeeRequest;
import Client.Dto.EmployeeResponse;
import Client.Entity.Employee;

public class EmployeeMapper {

    public static EmployeeResponse toResponse(Employee employee) {
        return EmployeeResponse.builder()
                .employeeId(employee.getEmployeeId())
                .fullname(employee.getFullname())
                .birthDay(employee.getBirthDay())
                .employeeCode(employee.getEmployeeCode())
                .email(employee.getEmail())
                .positionName(employee.getPosition() != null ? employee.getPosition().getName() : null)
                .managerId(employee.getManager() != null ? employee.getManager().getEmployeeId() : null)
                .cccd(employee.getCccd())
                .status(employee.getStatus())
                .userId(employee.getUser() != null ? employee.getUser().getId() : null)
                .build();
    }

    public static Employee toEntity(EmployeeRequest request) {
        return Employee.builder()
                .fullname(request.getFullname())
                .birthDay(request.getBirthDay())
                .employeeCode(request.getEmployeeCode())
                .email(request.getEmail())
                .cccd(request.getCccd())
                .status(request.getStatus())
                .build();
    }
}