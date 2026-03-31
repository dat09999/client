package Client.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "postion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID", length = 10)
    private Long id;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "salarypermonth", length = 10)
    private Integer salaryPerMonth;
}