package Client.Service.impl;

import Client.Dto.EmployeeRequest;
import Client.Dto.EmployeeResponse;
import Client.Dto.PageResponse;
import Client.Entity.Employee;
import Client.Entity.Position;
import Client.Entity.User;
import Client.Mapper.EmployeeMapper;
import Client.Repository.EmployeeRepository;
import Client.Repository.PositionRepository;
import Client.Repository.UserRepository;
import Client.Service.IEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class IEmployeeServiceImpl implements IEmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PositionRepository positionRepository;
    private final UserRepository userRepository;

    @Override
    public PageResponse<EmployeeResponse> getAllByPostion(String positionName, Pageable pageable) {
        Position position = positionRepository.findByName(positionName)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy position: " + positionName));

        Page<EmployeeResponse> page = employeeRepository
                .findAllByPosition(position, pageable)
                .map(EmployeeMapper::toResponse);

        return PageResponse.<EmployeeResponse>builder()
                .content(page.getContent())
                .currentPage(page.getNumber())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }

    @Override
    public PageResponse<EmployeeResponse> getAll(Pageable pageable) {
        Page<EmployeeResponse> page = employeeRepository.findAll(pageable)
                .map(EmployeeMapper::toResponse);

        return PageResponse.<EmployeeResponse>builder()
                .content(page.getContent())
                .currentPage(page.getNumber())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }

    @Override
    public EmployeeResponse getById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy employee với id: " + id));
        return EmployeeMapper.toResponse(employee);
    }

    @Override
    public EmployeeResponse create(EmployeeRequest request) {
        Employee employee = EmployeeMapper.toEntity(request);

        if (request.getPostionId() != null) {
            Position position = positionRepository.findById(request.getPostionId())
                    .orElseThrow(() -> new RuntimeException(
                            "Không tìm thấy position với id: " + request.getPostionId()));
            employee.setPosition(position);
        }

        if (request.getManagerId() != null) {
            Employee manager = employeeRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new RuntimeException(
                            "Không tìm thấy manager với id: " + request.getManagerId()));
            employee.setManager(manager);
        }

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException(
                            "Không tìm thấy user với id: " + request.getUserId()));
            employee.setUser(user);
        }

        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.toResponse(savedEmployee);
    }

    @Override
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy employee với id: " + id));

        if (request.getFullname() != null && !request.getFullname().isBlank()) {
            employee.setFullname(request.getFullname());
        }

        if (request.getBirthDay() != null) {
            employee.setBirthDay(request.getBirthDay());
        }

        if (request.getEmployeeCode() != null && !request.getEmployeeCode().isBlank()) {
            employee.setEmployeeCode(request.getEmployeeCode());
        }

        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            employee.setEmail(request.getEmail());
        }

        if (request.getCccd() != null && !request.getCccd().isBlank()) {
            employee.setCccd(request.getCccd());
        }

        if (request.getStatus() != null) {
            employee.setStatus(request.getStatus());
        }

        if (request.getPostionId() != null) {
            Position position = positionRepository.findById(request.getPostionId())
                    .orElseThrow(() -> new RuntimeException(
                            "Không tìm thấy position với id: " + request.getPostionId()));
            employee.setPosition(position);
        }

        if (request.getManagerId() != null) {
            Employee manager = employeeRepository.findById(request.getManagerId())
                    .orElseThrow(() -> new RuntimeException(
                            "Không tìm thấy manager với id: " + request.getManagerId()));
            employee.setManager(manager);
        }

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new RuntimeException(
                            "Không tìm thấy user với id: " + request.getUserId()));
            employee.setUser(user);
        }

        Employee updatedEmployee = employeeRepository.save(employee);
        return EmployeeMapper.toResponse(updatedEmployee);
    }

    @Override
    public void delete(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy employee với id: " + id));
        employeeRepository.delete(employee);
    }
}