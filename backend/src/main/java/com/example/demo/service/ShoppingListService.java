package com.example.demo.service;

import com.example.demo.dto.ShoppingListResponse;
import com.example.demo.entity.Product;
import com.example.demo.entity.ShoppingList;
import com.example.demo.entity.ShoppingListItem;
import com.example.demo.entity.User;
import com.example.demo.mapper.ShoppingListMapper;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ShoppingListItemRepository;
import com.example.demo.repository.ShoppingListRepository;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ShoppingListService {

    private final ShoppingListRepository shoppingListRepository;
    private final ShoppingListItemRepository shoppingListItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ShoppingListMapper shoppingListMapper;

    public ShoppingListResponse createShoppingList(Long userId, String name) {
        User user = userRepository.findById(userId.intValue())
                .orElseThrow(() -> new RuntimeException("User not found"));

        ShoppingList shoppingList = new ShoppingList();
        shoppingList.setUser(user);
        shoppingList.setName(name);
        shoppingList.setItems(new ArrayList<>());

        ShoppingList saved = shoppingListRepository.save(shoppingList);
        return shoppingListMapper.toResponse(saved);
    }

    public List<ShoppingListResponse> getUserShoppingLists(Long userId) {
        List<ShoppingList> lists = shoppingListRepository.findByUserId(userId.intValue());
        return shoppingListMapper.toResponseList(lists);
    }

    public ShoppingListResponse getShoppingListById(Long listId, Long userId) {
        ShoppingList shoppingList = shoppingListRepository
                .findByIdAndUserId(listId, userId.intValue())
                .orElseThrow(() -> new RuntimeException("Shopping list not found"));
        return shoppingListMapper.toResponse(shoppingList);
    }

    public ShoppingListResponse addItemToList(Long listId, Long userId, Long productId, Integer quantity) {
        ShoppingList shoppingList = shoppingListRepository
                .findByIdAndUserId(listId, userId.intValue())
                .orElseThrow(() -> new RuntimeException("Shopping list not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check if item already exists
        Optional<ShoppingListItem> existingItem = shoppingListItemRepository
                .findByShoppingListIdAndProductId(listId, productId);

        if (existingItem.isPresent()) {
            // Update quantity
            ShoppingListItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            shoppingListItemRepository.save(item);
        } else {
            // Add new item
            ShoppingListItem newItem = new ShoppingListItem();
            newItem.setShoppingList(shoppingList);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            shoppingList.getItems().add(newItem);
            shoppingListItemRepository.save(newItem);
        }

        ShoppingList updated = shoppingListRepository.save(shoppingList);
        return shoppingListMapper.toResponse(updated);
    }

    public ShoppingListResponse updateItemQuantity(Long listId, Long userId, Long itemId, Integer quantity) {
        ShoppingList shoppingList = shoppingListRepository
                .findByIdAndUserId(listId, userId.intValue())
                .orElseThrow(() -> new RuntimeException("Shopping list not found"));

        ShoppingListItem item = shoppingListItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (!item.getShoppingList().getId().equals(listId)) {
            throw new RuntimeException("Item does not belong to this shopping list");
        }

        if (quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than 0");
        }

        item.setQuantity(quantity);
        shoppingListItemRepository.save(item);

        ShoppingList updated = shoppingListRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("Shopping list not found"));
        return shoppingListMapper.toResponse(updated);
    }

    public void removeItemFromList(Long listId, Long userId, Long productId) {
        ShoppingList shoppingList = shoppingListRepository
                .findByIdAndUserId(listId, userId.intValue())
                .orElseThrow(() -> new RuntimeException("Shopping list not found"));

        shoppingListItemRepository.deleteByShoppingListIdAndProductId(listId, productId);
    }

    public void deleteShoppingList(Long listId, Long userId) {
        ShoppingList shoppingList = shoppingListRepository
                .findByIdAndUserId(listId, userId.intValue())
                .orElseThrow(() -> new RuntimeException("Shopping list not found"));

        shoppingListRepository.delete(shoppingList);
    }
}