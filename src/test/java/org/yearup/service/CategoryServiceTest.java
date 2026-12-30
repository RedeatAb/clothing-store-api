package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Enables Mockito
class CategoryServiceTest
{
    @Mock // Simulates the repository
    private CategoryRepository categoryRepository;

    @InjectMocks // Injects the mock into the service
    private CategoryService categoryService;
    @Test
    void getAllCategories_shouldReturnAllCategories()
    {
        // ARRANGE

        // Create the first category
        Category hoodies = new Category();
        hoodies.setCategoryId(1);
        hoodies.setName("Hoodies");

        // Create the second category
        Category shirts = new Category();
        shirts.setCategoryId(2);
        shirts.setName("T-Shirts");

        // Simulate repository results
        when(categoryRepository.findAll())
                .thenReturn(List.of(hoodies, shirts));

        // ACT

        // Retrieve all categories
        List<Category> results = categoryService.getAllCategories();

        // ASSERT

        // Verify both categories are returned
        assertEquals(2, results.size());
        assertTrue(results.contains(hoodies));
        assertTrue(results.contains(shirts));

        // Verify the repository was called
        verify(categoryRepository).findAll();
    }
}