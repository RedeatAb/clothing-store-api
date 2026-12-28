package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {

        // get all categories from MySQL
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // Find category by ID or return a 404 error
        //search using primary key
        // throws an exception iif no category exists
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));
    }

    public Category create(Category category)
    {
        // Reset the ID to ensure a new category is created
        //this prevents client-supplied ID from accidentally
        // targeting an existing category.
        category.setCategoryId(0);

        // Save the new category to the database
        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {
        // Retrieve the existing category
        Category existing = getById(categoryId);

        // Update the category information
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        // Save the updated category
        return categoryRepository.save(existing);

    }

    public void delete(int categoryId)
    {
        // Verify that the category exists
        getById(categoryId);

        // Delete the category from the database
        categoryRepository.deleteById(categoryId);
    }
}
