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
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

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
    @Test
    void addProduct_shouldAddNewProduct()
    {
        // ARRANGE

        // Create the product to add
        Product product = new Product();
        product.setProductId(5);
        product.setName("Classic Hoodie");
        product.setPrice(new BigDecimal("25.00"));

        // Create the expected cart item
        CartItem cartItem = new CartItem();
        cartItem.setUserId(1);
        cartItem.setProductId(5);
        cartItem.setQuantity(1);

        // Simulate finding the product
        when(productService.getById(5))
                .thenReturn(product);

        // Simulate the product not being in the cart
        when(shoppingCartRepository.findByUserIdAndProductId(1, 5))
                .thenReturn(null);

        // Simulate retrieving the cart after saving
        when(shoppingCartRepository.findByUserId(1))
                .thenReturn(List.of(cartItem));

        // ACT

        // Add product 5 to user 1's cart
        ShoppingCart result = shoppingCartService.addProduct(1, 5);

        // ASSERT

        // Verify the product is in the cart
        assertTrue(result.contains(5));

        // Verify the starting quantity
        assertEquals(1, result.get(5).getQuantity());

        // Verify the cart total
        assertEquals(new BigDecimal("25.00"), result.getTotal());

        // Verify the new cart item was saved correctly
        verify(shoppingCartRepository).save(argThat(item ->
                item.getUserId() == 1 &&
                        item.getProductId() == 5 &&
                        item.getQuantity() == 1
        ));
    }
    @Test
    void addProduct_shouldIncreaseExistingQuantity()
    {
        // ARRANGE

        // Create an existing cart item
        CartItem existing = new CartItem();
        existing.setUserId(1);
        existing.setProductId(5);
        existing.setQuantity(2);

        // Create the associated product
        Product product = new Product();
        product.setProductId(5);
        product.setPrice(new BigDecimal("25.00"));

        // Simulate finding the product
        when(productService.getById(5))
                .thenReturn(product);

        // Simulate finding an existing cart item
        when(shoppingCartRepository.findByUserIdAndProductId(1, 5))
                .thenReturn(existing);

        // Simulate retrieving the updated cart
        when(shoppingCartRepository.findByUserId(1))
                .thenReturn(List.of(existing));

        // ACT

        // Add the same product again
        ShoppingCart result = shoppingCartService.addProduct(1, 5);

        // ASSERT

        // Verify the existing quantity increased
        assertEquals(3, existing.getQuantity());

        // Verify there is only one distinct product
        assertEquals(1, result.getItems().size());

        // Verify the returned quantity
        assertEquals(3, result.get(5).getQuantity());

        // Verify the updated total
        assertEquals(new BigDecimal("75.00"), result.getTotal());

        // Verify the existing cart item was saved
        verify(shoppingCartRepository).save(same(existing));
    }
    @Test
    void updateQuantity_shouldUpdateExistingQuantity()
    {
        // ARRANGE

        // Create an existing cart item
        CartItem existing = new CartItem();
        existing.setUserId(1);
        existing.setProductId(5);
        existing.setQuantity(2);

        // Create the associated product
        Product product = new Product();
        product.setProductId(5);
        product.setPrice(new BigDecimal("25.00"));

        // Simulate finding the existing cart item
        when(shoppingCartRepository.findByUserIdAndProductId(1, 5))
                .thenReturn(existing);

        // Simulate retrieving the updated cart
        when(shoppingCartRepository.findByUserId(1))
                .thenReturn(List.of(existing));

        // Simulate retrieving product details
        when(productService.getById(5))
                .thenReturn(product);

        // ACT

        // Change the quantity from 2 to 5
        ShoppingCart result = shoppingCartService.updateQuantity(1, 5, 5);

        // ASSERT

        // Verify the existing quantity changed
        assertEquals(5, existing.getQuantity());

        // Verify the returned cart quantity
        assertEquals(5, result.get(5).getQuantity());

        // Verify the updated total
        assertEquals(new BigDecimal("125.00"), result.getTotal());

        // Verify the existing item was saved
        verify(shoppingCartRepository).save(existing);
    }
    @Test
    void clearCart_shouldRemoveAllCartItems()
    {
        // ARRANGE

        // Simulate retrieving an empty cart after deletion
        when(shoppingCartRepository.findByUserId(1))
                .thenReturn(List.of());

        // ACT

        // Clear user 1's shopping cart
        ShoppingCart result = shoppingCartService.clearCart(1);

        // ASSERT

        // Verify the cart is empty
        assertTrue(result.getItems().isEmpty());

        // Verify the number of products is zero
        assertEquals(0, result.getItems().size());

        // Verify the cart total is zero
        assertEquals(BigDecimal.ZERO, result.getTotal());

        // Verify all cart items for user 1 were deleted
        verify(shoppingCartRepository).deleteByUserId(1);

        // Verify the updated cart was retrieved
        verify(shoppingCartRepository).findByUserId(1);
    }
    @Test
    void updateQuantity_shouldRejectInvalidQuantity()
    {
        // ARRANGE

        // Create an existing cart item
        CartItem existing = new CartItem();
        existing.setUserId(1);
        existing.setProductId(5);
        existing.setQuantity(2);

        // Simulate finding the existing cart item
        when(shoppingCartRepository.findByUserIdAndProductId(1, 5))
                .thenReturn(existing);

        // ACT

        // Attempt to update the quantity to zero
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> shoppingCartService.updateQuantity(1, 5, 0)
        );

        // ASSERT

        // Verify the status code is 400
        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());

        // Verify the exception message
        assertEquals("Quantity must be greater than zero",
                exception.getReason());

        // Verify the original quantity remains unchanged
        assertEquals(2, existing.getQuantity());

        // Verify the invalid quantity was never saved
        verify(shoppingCartRepository, never()).save(any(CartItem.class));
    }
}
