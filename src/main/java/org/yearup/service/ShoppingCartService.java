package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;
import org.yearup.models.CartItem;
import java.util.List;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCartItem;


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

    // add additional methods here
}
