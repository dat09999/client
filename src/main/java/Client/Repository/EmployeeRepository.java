package Client.Repository;


import Client.Entity.Employee;
import Client.Entity.Position;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Page<Employee> findAllByPosition(Position position, Pageable pageable);
    Page<Employee> findAll(Pageable pageable);
}
