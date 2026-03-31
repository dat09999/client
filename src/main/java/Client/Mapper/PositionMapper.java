package Client.Mapper;
import Client.Dto.PositionRequest;
import Client.Dto.PositionResponse;
import Client.Entity.Position;


public class PositionMapper {

    public static PositionResponse toResponse(Position position) {
        return PositionResponse.builder()
                .id(position.getId())
                .name(position.getName())
                .salaryPerMonth(position.getSalaryPerMonth())
                .build();
    }

    public static Position toEntity(PositionRequest request) {
        return Position.builder()
                .name(request.getName())
                .salaryPerMonth(request.getSalaryPerMonth())
                .build();
    }
}