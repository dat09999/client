package Client.Service;


import Client.Dto.EmployeeRequest;
import Client.Dto.EmployeeResponse;
import Client.Dto.PageResponse;


import org.springframework.data.domain.Pageable;

public interface IEmployeeService {
    PageResponse<EmployeeResponse> getAllByPostion(String PositionName, Pageable pageable);
    PageResponse<EmployeeResponse> getAll(Pageable pageable);
    EmployeeResponse getById(Long id);
    EmployeeResponse create(EmployeeRequest employee);
    EmployeeResponse update(Long id, EmployeeRequest employee);
    void delete(Long id);
}