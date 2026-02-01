package com.example.demo.repository;

import com.example.demo.entity.ShoppingList;
import com.example.demo.entity.ShoppingListItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ShoppingListItemRepository extends JpaRepository<ShoppingListItem, Long> {
    Optional<ShoppingListItem> findByShoppingListIdAndProductId(Long shoppingListId, Long productId);
    void deleteByShoppingListIdAndProductId(Long shoppingListId, Long productId);
}
