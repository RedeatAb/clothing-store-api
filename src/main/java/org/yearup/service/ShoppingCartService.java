package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;
import org.yearup.models.CartItem;
import java.util.List;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCartItem;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ShoppingCartService
{
    // Retrieves shopping cart records from the database
    private final ShoppingCartRepository shoppingCartRepository;

    // Retrieves full product information
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        // Retrieve the user's cart records
        List<CartItem> cartItems =
                shoppingCartRepository.findByUserId(userId);

        // Create an empty shopping cart
        ShoppingCart cart = new ShoppingCart();

        // Loop through each database cart item
        for (CartItem cartItem : cartItems)
        {
            // Retrieve the full product information
            Product product =
                    productService.getById(cartItem.getProductId());

            // Create an individual shopping cart item
            ShoppingCartItem item = new ShoppingCartItem();

            item.setProduct(product);
            item.setQuantity(cartItem.getQuantity());

            // Add the item to the shopping cart
            cart.add(item);
        }

        return cart;
    }
    public ShoppingCart addProduct(int userId, int productId)
    {
        // Verify that the product exists
        productService.getById(productId);

        // Check if the product is already in the user's cart
        CartItem cartItem = shoppingCartRepository
                .findByUserIdAndProductId(userId, productId);
       //Checks whether the product is already in the cart
        if (cartItem != null)
        {
            // Increase the existing quantity
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        }
        //Creates a new database record
        else
        {
            // Create a new cart item
            cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
            cartItem.setQuantity(1);
        }

        // Save the cart item to the database
        shoppingCartRepository.save(cartItem);

        // Return the updated shopping cart
        return getByUserId(userId);
    }
    //tells Spring to execute the method within
    // a database transaction.
    @Transactional
    public ShoppingCart clearCart(int userId)
    {
        // Delete all cart items belonging to the user
        shoppingCartRepository.deleteByUserId(userId);

        // Return the empty shopping cart
        return getByUserId(userId);
    }

    // add additional methods
    public ShoppingCart updateQuantity(int userId, int productId, int quantity)
    {
        // Find the existing product in the user's cart
        CartItem cartItem = shoppingCartRepository
                .findByUserIdAndProductId(userId, productId);

        // Verify the product exists in the cart
        if (cartItem == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product not found in cart");
        }

        // Prevent invalid quantities
        if (quantity <= 0)
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }

        // Update the quantity
        cartItem.setQuantity(quantity);

        // Save the updated cart item
        shoppingCartRepository.save(cartItem);

        // Return the updated shopping cart
        return getByUserId(userId);
    }
}
