package Client.Dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PositionResponse {

    private Long id;
    private String name;
    private Integer salaryPerMonth;
}