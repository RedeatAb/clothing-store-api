package org.yearup.models;

import jakarta.persistence.*;
// Maps this Java class to a database table
@Entity
@Table(name = "shopping_cart")
public class CartItem
{
    // Automatically generates a unique cart item ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private int cartItemId;
    // Identifies the owner of the cart item
    @Column(name = "user_id")
    private int userId;
    // Identifies the product added to the cart
    @Column(name = "product_id")
    private int productId;
    // Sets the default quantity to one
    @Column(name = "quantity")
    private int quantity = 1;

    //uniquely identifies the cart record
    public int getCartItemId()
    {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId)
    {
        this.cartItemId = cartItemId;
    }
    //Identifies the customer
    public int getUserId()
    {
        return userId;
    }

    public void setUserId(int userId)
    {
        this.userId = userId;
    }

    //Identifies the selected product
    public int getProductId()
    {
        return productId;
    }

    public void setProductId(int productId)
    {
        this.productId = productId;
    }
    //Stores how many units the customer wants
    public int getQuantity()
    {
        return quantity;
    }

    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }
}
