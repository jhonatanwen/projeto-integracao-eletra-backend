package com.eletra.service;

import com.eletra.dto.LineDTO;
import com.eletra.model.LineEntity;
import com.eletra.repository.LineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LineService {
    protected LineRepository lineRepository;

    public LineService() {}

    @Autowired
    public LineService(LineRepository lineRepository) {
        this.lineRepository = lineRepository;
    }

    public List<LineDTO> getAllLines() {
        return lineRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    private LineDTO toDTO(LineEntity entity) {
        return LineDTO.builder()
                .withId(entity.getId())
                .withName(entity.getName())
                .build();
    }
}
