package org.yearup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.yearup.models.CartItem;

import java.util.List;

@Repository
public interface ShoppingCartRepository extends JpaRepository<CartItem, Integer>
{
    // Retrieves all cart items belonging to a user
    List<CartItem> findByUserId(int userId);

    // Finds a specific product in a user's cart
    CartItem findByUserIdAndProductId(int userId, int productId);

    // Removes all cart items belonging to a user
    void deleteByUserId(int userId);
}
