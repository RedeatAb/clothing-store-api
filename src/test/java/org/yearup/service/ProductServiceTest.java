package org.yearup.service;

// JUnit testing annotations
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

// Mockito testing tools
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

// Product model and repository
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

// Assertion and mocking methods
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Enables Mockito
class ProductServiceTest
{
    @Mock // Creates a fake repository
    private ProductRepository productRepository;

    @InjectMocks // Injects the mock into the service
    private ProductService productService;
    @Test // Marks this method as a unit test
    void search_shouldReturnFeaturedAndNonFeaturedProducts()
    {
        // ARRANGE

        // Create a featured product
        Product featured = new Product();
        featured.setProductId(1);
        featured.setName("Hoodie");
        featured.setPrice(new BigDecimal("89.99"));
        featured.setFeatured(true);

        // Create a non-featured product
        Product nonFeatured = new Product();
        nonFeatured.setProductId(2);
        nonFeatured.setName("T-Shirt");
        nonFeatured.setPrice(new BigDecimal("29.99"));
        nonFeatured.setFeatured(false);

        // Simulate the repository returning both products
        when(productRepository.findAll())
                .thenReturn(List.of(featured, nonFeatured));

        // ACT

        // Search without any filters
        List<Product> results = productService.search(
                null, null, null, null);

        // ASSERT

        // Verify that two products are returned
        assertEquals(2, results.size());

        // Verify that both products are included
        assertTrue(results.contains(featured));
        assertTrue(results.contains(nonFeatured));

        // Verify that the repository was called
        verify(productRepository).findAll();
    }
    @Test
    void search_shouldFilterByMinimumPrice()
    {
        // ARRANGE

        // Create a cheaper product
        Product cheap = new Product();
        cheap.setProductId(1);
        cheap.setPrice(new BigDecimal("20.00"));

        // Create a more expensive product
        Product expensive = new Product();
        expensive.setProductId(2);
        expensive.setPrice(new BigDecimal("80.00"));

        // Simulate the repository results
        when(productRepository.findAll())
                .thenReturn(List.of(cheap, expensive));

        // ACT

        // Search for products costing $50 or more
        List<Product> results = productService.search(
                null, new BigDecimal("50.00"), null, null);

        // ASSERT

        // Verify only one product is returned
        assertEquals(1, results.size());

        // Verify the correct product is returned
        assertTrue(results.contains(expensive));

        // Verify the cheaper product is excluded
        assertFalse(results.contains(cheap));
    }
    @Test
    void search_shouldFilterByMaximumPrice()
    {
        // ARRANGE

        // Create a cheaper product
        Product cheap = new Product();
        cheap.setProductId(1);
        cheap.setPrice(new BigDecimal("20.00"));

        // Create a product at the maximum price
        Product affordable = new Product();
        affordable.setProductId(2);
        affordable.setPrice(new BigDecimal("50.00"));

        // Create an expensive product
        Product expensive = new Product();
        expensive.setProductId(3);
        expensive.setPrice(new BigDecimal("80.00"));

        // Simulate repository results
        when(productRepository.findAll())
                .thenReturn(List.of(cheap, affordable, expensive));

        // ACT

        // Search for products costing $50 or less
        List<Product> results = productService.search(
                null, null, new BigDecimal("50.00"), null);

        // ASSERT

        // Verify two products are returned
        assertEquals(2, results.size());

        // Verify affordable products are included
        assertTrue(results.contains(cheap));
        assertTrue(results.contains(affordable));

        // Verify expensive product is excluded
        assertFalse(results.contains(expensive));
    }
    @Test
    void search_shouldFilterByCategory()
    {
        // ARRANGE

        // Create the first hoodie
        Product hoodie1 = new Product();
        hoodie1.setProductId(1);
        hoodie1.setCategoryId(1);
        hoodie1.setName("Classic Hoodie");

        // Create the second hoodie
        Product hoodie2 = new Product();
        hoodie2.setProductId(2);
        hoodie2.setCategoryId(1);
        hoodie2.setName("Champion Hoodie");

        // Simulate products belonging to category 1
        when(productRepository.findByCategoryId(1))
                .thenReturn(List.of(hoodie1, hoodie2));

        // ACT

        // Search for products in category 1
        List<Product> results = productService.search(
                1, null, null, null);

        // ASSERT

        // Verify two products are returned
        assertEquals(2, results.size());

        // Verify both products are included
        assertTrue(results.contains(hoodie1));
        assertTrue(results.contains(hoodie2));

        // Verify the correct category query was called
        verify(productRepository).findByCategoryId(1);

        // Verify findAll was not called
        verify(productRepository, never()).findAll();
    }
    @Test
    void search_shouldFilterBySubCategory()
    {
        // ARRANGE

        // Create a black hoodie
        Product blackHoodie = new Product();
        blackHoodie.setProductId(1);
        blackHoodie.setSubCategory("Black");

        // Create a black T-shirt
        Product blackShirt = new Product();
        blackShirt.setProductId(2);
        blackShirt.setSubCategory("BLACK");

        // Create a white hoodie
        Product whiteHoodie = new Product();
        whiteHoodie.setProductId(3);
        whiteHoodie.setSubCategory("White");

        // Simulate repository results
        when(productRepository.findAll())
                .thenReturn(List.of(blackHoodie, blackShirt, whiteHoodie));

        // ACT

        // Search for black clothing
        List<Product> results = productService.search(
                null, null, null, "black");

        // ASSERT

        // Verify two products are returned
        assertEquals(2, results.size());

        // Verify matching products are included
        assertTrue(results.contains(blackHoodie));
        assertTrue(results.contains(blackShirt));

        // Verify non-matching product is excluded
        assertFalse(results.contains(whiteHoodie));
    }
    @Test
    void update_shouldUpdateProductStock()
    {
        // ARRANGE

        // Create the existing product
        Product existing = new Product();
        existing.setProductId(1);
        existing.setName("Classic Hoodie");
        existing.setStock(25);

        // Create the updated product
        Product updated = new Product();
        updated.setName("Classic Hoodie");
        updated.setStock(50);

        // Simulate finding the existing product
        when(productRepository.findById(1))
                .thenReturn(Optional.of(existing));

        // Simulate saving the updated product
        when(productRepository.save(existing))
                .thenReturn(existing);

        // ACT

        // Update the product
        Product result = productService.update(1, updated);

        // ASSERT

        // Verify the stock changed to 50
        assertEquals(50, result.getStock());

        // Verify the original product ID is preserved
        assertEquals(1, result.getProductId());

        // Verify the updated product was saved
        verify(productRepository).save(existing);
    }
}
