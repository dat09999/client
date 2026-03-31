package Client.Service;

import Client.Dto.*;
import org.springframework.data.domain.Pageable;

public interface PositionService {
    public void add(PositionRequest a);
    public PositionResponse Update(PositionUpdate b);
    public void delete(Long id);
    PageResponse<PositionResponse> getAll(Pageable pageable);
}
