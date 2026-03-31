package Client.Controller;

import Client.Dto.EmployeeRequest;
import Client.Dto.EmployeeResponse;
import Client.Dto.PageResponse;
import Client.Service.IEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final IEmployeeService employeeService;

    @GetMapping
    public PageResponse<EmployeeResponse> getAll(Pageable pageable) {
        return employeeService.getAll(pageable);
    }

    @GetMapping("/position")
    public PageResponse<EmployeeResponse> getAllByPosition(
            @RequestParam("name") String positionName,
            Pageable pageable
    ) {
        return employeeService.getAllByPostion(positionName, pageable);
    }

    @GetMapping("/{id}")
    public EmployeeResponse getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @PostMapping
    public EmployeeResponse create(@RequestBody EmployeeRequest request) {
        return employeeService.create(request);
    }

    @PutMapping("/{id}")
    public EmployeeResponse update(
            @PathVariable Long id,
            @RequestBody EmployeeRequest request
    ) {
        return employeeService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        employeeService.delete(id);
        return "Xóa employee thành công với id: " + id;
    }
}