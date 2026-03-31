package Client.Dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PositionRequest {

    private String name;
    private Integer salaryPerMonth;
}