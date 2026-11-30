package com.eletra.service;

import com.eletra.dto.ModelDTO;
import com.eletra.model.ModelEntity;
import com.eletra.repository.ModelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModelService {
    protected ModelRepository modelRepository;

    public ModelService() {}

    @Autowired
    public ModelService(ModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    public List<ModelDTO> getModelsByCategoryId(Integer categoryId) {
        return modelRepository.findByCategoryId(categoryId).stream()
                .map(entity -> toDTO(entity, categoryId))
                .collect(Collectors.toList());
    }

    public ModelDTO toDTO(ModelEntity entity, Integer categoryId) {
        return ModelDTO.builder()
                .withId(entity.getId())
                .withName(entity.getName())
                .withCategoryId(categoryId)
                .build();
    }
}
