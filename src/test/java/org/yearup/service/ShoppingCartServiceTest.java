package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShoppingCartServiceTest
{
    // Mock the shopping cart repository
    @Mock
    private ShoppingCartRepository shoppingCartRepository;

    // Mock the product service
    @Mock
    private ProductService productService;

    // Inject both mocks into the shopping cart service
    @InjectMocks
    private ShoppingCartService shoppingCartService;

    @Test
    void getByUserId_shouldReturnShoppingCart()
    {
        // ARRANGE

        // Create a cart item
        CartItem cartItem = new CartItem();
        cartItem.setUserId(1);
        cartItem.setProductId(5);
        cartItem.setQuantity(2);

        // Create the associated product
        Product product = new Product();
        product.setProductId(5);
        product.setName("Classic Hoodie");
        product.setPrice(new BigDecimal("25.00"));

        // Simulate retrieving cart items
        when(shoppingCartRepository.findByUserId(1))
                .thenReturn(List.of(cartItem));

        // Simulate retrieving product details
        when(productService.getById(5))
                .thenReturn(product);

        // ACT

        // Retrieve the shopping cart
        ShoppingCart result = shoppingCartService.getByUserId(1);

        // ASSERT

        // Verify the number of distinct products
        assertEquals(1, result.getItems().size());

        // Verify the correct product is included
        assertTrue(result.contains(5));

        // Verify the quantity
        assertEquals(2, result.get(5).getQuantity());

        // Verify the total price
        assertEquals(new BigDecimal("50.00"), result.getTotal());

        // Verify both dependencies were called
        verify(shoppingCartRepository).findByUserId(1);
        verify(productService).getById(5);
    }
}
