package org.yearup.controllers;
// control layer receives web requests

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;
//adding the annotations
// handles http request
@RestController
//establish base url
@RequestMapping("/categories")
//allows request from front-end
@CrossOrigin

public class CategoriesController
{
    //services handling business logic
    private CategoryService categoryService;
    private ProductService productService;


    // create an Autowired constructor to inject the categoryService and productService
    //injects the services into controller
    @Autowired
    public CategoriesController(CategoryService categoryService,
                                ProductService productService)
    {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // add the appropriate annotation for a get action
    //handles GET requests to /categories
    @GetMapping
    public List<Category> getAll()
    {
        // Retrieves all categories through the service
        return categoryService.getAllCategories();
    }

    // add the appropriate annotation for a get action
    // Handles GET requests for a specific category
    @GetMapping("/{id}")
    public Category getById(@PathVariable int id)
    {
        // returns the category through the service
        return categoryService.getById(id);
    }

    // the url to return all products in category 1 would look like this
    // https://localhost:8080/categories/1/products
    @GetMapping("{categoryId}/products")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {
        // Retrieves products through the product service
        return productService.listByCategoryId(categoryId);
    }

    // add annotation to call this method for a POST action
    // add annotation to ensure that only an ADMIN can call this function
    // Handles POST requests to create a new category
    // RequestBody Converts incoming JSON into a Java object
    @PostMapping
    // Restricts category creation to administrators
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        // Creates and saves the new category
        Category newCategory = categoryService.create(category);

        // Returns the created category with HTTP status 201
        return ResponseEntity.status(HttpStatus.CREATED).body(newCategory);
    }

    // add annotation to call this method for a PUT (update) action - the url path must include the categoryId
    // add annotation to ensure that only an ADMIN can call this function
    // Handles requests to update a category
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        // update the category by id and return the updated category (200 OK)
        return categoryService.update(id, category);
    }


    // add annotation to call this method for a DELETE action - the url path must include the categoryId
    // add annotation to ensure that only an ADMIN can call this function
    // Handles DELETE requests for a category
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // delete the category by id and return status 204 No Content
        // Deletes the category through the service
        categoryService.delete(id);

        // Returns HTTP 204 with no response body
        return ResponseEntity.noContent().build();
    }
}
