package org.yearup.controllers;

import org.yearup.models.ShoppingCart;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.yearup.models.ShoppingCartItem;

import java.security.Principal;

// convert this class to a REST controller
// only logged in users should have access to these actions
//Converts Java responses into JSON
@RestController
//Establishes the base URL
@RequestMapping("/cart")
//Allows cross-origin frontend requests
@CrossOrigin
//restricts access to logged-in users
@PreAuthorize("isAuthenticated()")
//Inject the required services


public class ShoppingCartController
{
    // a shopping cart controller depends on the service layer
    private ShoppingCartService shoppingCartService;
    private UserService userService;

    // Inject the required services
    public ShoppingCartController(
            ShoppingCartService shoppingCartService,
            UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }
    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        // Get the authenticated username
        String userName = principal.getName();

        // Find the user in the database
        User user = userService.getByUserName(userName);

        // Retrieve the user's ID
        int userId = user.getId();

        // Return the user's shopping cart
        return shoppingCartService.getByUserId(userId);
    }

    // add a POST method to add a product to the cart - the url should be
    // https://localhost:8080/cart/products/15  (15 is the productId to be added)
    // return the updated cart with status 201 Created
    @PostMapping("/products/{id}")
    public ResponseEntity<ShoppingCart> addProduct(
            @PathVariable("id") int productId,
            Principal principal)
    {
        // Identify the logged-in user
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Add the product to the user's cart
        ShoppingCart cart =
                shoppingCartService.addProduct(userId, productId);

        // Return the updated cart with status 201
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }



    // add a PUT method to update an existing product in the cart - the url should be
    // https://localhost:8080/cart/products/15  (15 is the productId to be updated)
    // the BODY should be a ShoppingCartItem - quantity is the only value that will be updated; return the cart (200 OK)
    @PutMapping("/products/{id}")
    public ShoppingCart updateQuantity(
            @PathVariable("id") int productId,
            @RequestBody ShoppingCartItem item,
            Principal principal)
    {
        // Identify the logged-in user
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Update only the product quantity
        return shoppingCartService.updateQuantity(
                userId, productId, item.getQuantity());
    }

    // add a DELETE method to clear all products from the current users cart
    // https://localhost:8080/cart  - return the (now empty) cart so the front end can refresh it (200 OK)
    @DeleteMapping
    public ShoppingCart clearCart(Principal principal)
    {
        // Identify the logged-in user
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // Clear the user's shopping cart
        return shoppingCartService.clearCart(userId);
    }

}
