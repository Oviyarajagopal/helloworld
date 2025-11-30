package com.grocery.service;

import com.grocery.model.GroceryList;
import com.grocery.repository.GroceryListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

	public class GroceryListservice {
    @Autowired
    private GroceryListRepository groceryListRepository;

    public List<GroceryList> getAllLists() {
        return groceryListRepository.findAll();
    }

    public GroceryList addList(GroceryList list) {
        // Set reference for all items
        if(list.getItems() != null) {
            list.getItems().forEach(item -> item.setGroceryList(list));
        }
        return groceryListRepository.save(list);
    }
}
