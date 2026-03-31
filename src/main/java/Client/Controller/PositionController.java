package Client.Controller;

import Client.Dto.*;
import Client.Service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/positions")
@RequiredArgsConstructor
public class PositionController {

    private final PositionService positionService;

    @PostMapping
    public ResponseEntity<String> addPosition(@RequestBody PositionRequest request) {
        positionService.add(request);
        return ResponseEntity.ok("Add position successfully");
    }

    @PutMapping
    public ResponseEntity<PositionResponse> updatePosition(@RequestBody PositionUpdate request) {
        PositionResponse response = positionService.Update(request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePosition(@PathVariable Long id) {
        positionService.delete(id);
        return ResponseEntity.ok("Delete position successfully");
    }
    @GetMapping
    public PageResponse<PositionResponse> getAll(Pageable pageable) {
        return positionService.getAll(pageable);
    }
}