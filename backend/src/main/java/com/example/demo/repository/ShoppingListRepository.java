package com.example.demo.repository;


import com.example.demo.entity.ShoppingList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShoppingListRepository extends JpaRepository<ShoppingList, Long> {
    List<ShoppingList> findByUserId(Integer userId);

    Optional<ShoppingList> findByIdAndUserId(Long id, Integer userId);
}