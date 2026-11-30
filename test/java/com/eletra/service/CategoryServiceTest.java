package com.eletra.service;

import com.eletra.dto.CategoryDTO;
import com.eletra.model.CategoryEntity;
import com.eletra.model.LineEntity;
import com.eletra.repository.CategoryRepository;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

public class CategoryServiceTest {
    private final Integer lineId = 1;
    private CategoryEntity cronosOldEntity;
    private CategoryEntity cronosLEntity;
    private CategoryEntity cronosNGEntity;
    private CategoryRepository categoryRepository;
    private CategoryService categoryService;


    @Before
    public void setUp(){
        categoryRepository = mock(CategoryRepository.class);
        categoryService = spy(new CategoryService(categoryRepository));

        LineEntity cronosEntity = new LineEntity(lineId, "Cronos");

        cronosOldEntity = new CategoryEntity(1, "Cronos Old", cronosEntity);

        cronosLEntity = new CategoryEntity(2, "Cronos L", cronosEntity);

        cronosNGEntity = new CategoryEntity(3, "Cronos-NG", cronosEntity);
    }

    @Test
    public void testGetCategoriesByLineId(){
        List<CategoryEntity> categoryEntities = new ArrayList<>();
        categoryEntities.add(cronosOldEntity);
        categoryEntities.add(cronosLEntity);
        categoryEntities.add(cronosNGEntity);

        when(categoryRepository.findByLineId(lineId)).thenReturn(categoryEntities);

        List<CategoryDTO> result = categoryService.getCategoriesByLineId(1);

        assertEquals(3, result.size());

        assertEquals(lineId, result.get(0).getLineId());
        assertEquals(Integer.valueOf(1), result.get(0).getId());
        assertEquals(Integer.valueOf(2), result.get(1).getId());
        assertEquals(Integer.valueOf(3), result.get(2).getId());

        assertEquals("Cronos Old", result.get(0).getName());
        assertEquals("Cronos L", result.get(1).getName());
        assertEquals("Cronos-NG", result.get(2).getName());
    }
}
