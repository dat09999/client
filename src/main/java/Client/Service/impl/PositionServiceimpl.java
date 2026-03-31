package Client.Service.impl;

import Client.Dto.*;
import Client.Entity.Position;
import Client.Mapper.PositionMapper;
import Client.Repository.PositionRepository;
import Client.Service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PositionServiceimpl  implements PositionService {
    private final PositionRepository positionRepository;
    @Override
    public void add(PositionRequest a) {
        Position b=Position.builder()
                .name(a.getName())
                .salaryPerMonth(a.getSalaryPerMonth()).build();
        positionRepository.save(b);

    }

    @Override
    public PositionResponse Update(PositionUpdate b) {
        Position a=positionRepository.findById(b.getId()).orElseThrow(()->new RuntimeException("ko co"));
        if(b.getName()!=null&&!b.getName().isBlank()){
            a.setName(b.getName());
        }
        if(b.getSalary()!=null){
            a.setSalaryPerMonth(b.getSalary());
        }
        positionRepository.save(a);
        return PositionResponse.builder()
                .id(a.getId())
                .name(a.getName())
                .salaryPerMonth(a.getSalaryPerMonth())
                .build();

    }

    @Override
    public void delete(Long id) {
        Position a=positionRepository.findById(id).orElseThrow(()->new RuntimeException("ko co"));
        positionRepository.delete(a);


    }

    @Override
    public PageResponse<PositionResponse> getAll(Pageable pageable) {
        Page<PositionResponse>page=positionRepository.findAll(pageable).map(PositionMapper::toResponse);
        return PageResponse.<PositionResponse>builder()
                .content(page.getContent())
                .currentPage(page.getNumber())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }
}
