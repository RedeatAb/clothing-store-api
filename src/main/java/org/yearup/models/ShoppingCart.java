package org.yearup.models;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class ShoppingCart
{
    // Stores cart items using the product ID as the key
    private Map<Integer, ShoppingCartItem> items = new HashMap<>();
    //returns all cart items
    public Map<Integer, ShoppingCartItem> getItems()
    {
        return items;
    }
    //Replaces the cart items
    public void setItems(Map<Integer, ShoppingCartItem> items)
    {
        this.items = items;
    }
   // Checks whether a product is in the cart
    public boolean contains(int productId)
    {
        return items.containsKey(productId);
    }
    //Adds or replaces a cart item in the map
    // Stores the item using its product ID as the key
    public void add(ShoppingCartItem item)
    {
        items.put(item.getProductId(), item);
    }
   //Retrieves a specific cart item
    public ShoppingCartItem get(int productId)
    {
        return items.get(productId);
    }

    public BigDecimal getTotal()
    {
        // Calculate the total of all shopping cart items
        BigDecimal total = items.values()
                            .stream()
                            .map(ShoppingCartItem::getLineTotal)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

        return total;
    }

}
