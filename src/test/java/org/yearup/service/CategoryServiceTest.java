package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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
    @Test
    void getById_shouldReturnCorrectCategory()
    {
        // ARRANGE

        // Create a sample category
        Category category = new Category();
        category.setCategoryId(1);
        category.setName("Hoodies");

        // Simulate finding category 1
        when(categoryRepository.findById(1))
                .thenReturn(Optional.of(category));

        // ACT

        // Retrieve category by ID
        Category result = categoryService.getById(1);

        // ASSERT

        // Verify the correct ID is returned
        assertEquals(1, result.getCategoryId());

        // Verify the correct name is returned
        assertEquals("Hoodies", result.getName());

        // Verify the repository was called
        verify(categoryRepository).findById(1);
    }
    @Test
    void create_shouldSaveNewCategory()
    {
        // ARRANGE

        // Create a new category
        Category category = new Category();
        category.setCategoryId(99);
        category.setName("Accessories");
        category.setDescription("Clothing accessories");

        // Simulate the database-generated ID
        Category savedCategory = new Category();
        savedCategory.setCategoryId(8);
        savedCategory.setName("Accessories");
        savedCategory.setDescription("Clothing accessories");

        // Simulate saving the category
        when(categoryRepository.save(category))
                .thenReturn(savedCategory);

        // ACT

        // Create the category
        Category result = categoryService.create(category);

        // ASSERT

        // Verify the manually supplied ID was reset
        assertEquals(0, category.getCategoryId());

        // Verify the generated ID is returned
        assertEquals(8, result.getCategoryId());

        // Verify the category name
        assertEquals("Accessories", result.getName());

        // Verify the repository saved the category
        verify(categoryRepository).save(category);
    }
    @Test
    void update_shouldUpdateExistingCategory()
    {
        // ARRANGE

        // Create the existing category
        Category existing = new Category();
        existing.setCategoryId(1);
        existing.setName("Accessories");
        existing.setDescription("Basic accessories");

        // Create the updated category
        Category updated = new Category();
        updated.setName("Premium Accessories");
        updated.setDescription("High-quality accessories");

        // Simulate finding the existing category
        when(categoryRepository.findById(1))
                .thenReturn(Optional.of(existing));

        // Simulate saving the updated category
        when(categoryRepository.save(existing))
                .thenReturn(existing);

        // ACT

        // Update category 1
        Category result = categoryService.update(1, updated);

        // ASSERT

        // Verify the updated name
        assertEquals("Premium Accessories", result.getName());

        // Verify the updated description
        assertEquals("High-quality accessories", result.getDescription());

        // Verify the original ID is preserved
        assertEquals(1, result.getCategoryId());

        // Verify the repository saved the changes
        verify(categoryRepository).save(existing);
    }
    @Test
    void delete_shouldDeleteExistingCategory()
    {
        // ARRANGE

        // Create an existing category
        Category category = new Category();
        category.setCategoryId(1);
        category.setName("Accessories");

        // Simulate finding the category
        when(categoryRepository.findById(1))
                .thenReturn(Optional.of(category));

        // ACT

        // Delete category 1
        categoryService.delete(1);

        // ASSERT

        // Verify the service checked if the category exists
        verify(categoryRepository).findById(1);

        // Verify the correct category was deleted
        verify(categoryRepository).deleteById(1);
    }
    @Test
    void getById_shouldThrowExceptionWhenCategoryNotFound()
    {
        // ARRANGE

        // Simulate a category that does not exist
        when(categoryRepository.findById(999))
                .thenReturn(Optional.empty());

        // ACT

        // Capture the expected exception
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> categoryService.getById(999)
        );

        // ASSERT

        // Verify the status code is 404
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());

        // Verify the exception message
        assertEquals("Category not found", exception.getReason());

        // Verify the repository was called
        verify(categoryRepository).findById(999);
    }
}