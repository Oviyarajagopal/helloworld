
package com.grocery.controller;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class GroceryListController{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "grocery_list_id")
    private GroceryListController groceryList;

    public GroceryListController() {}

    public GroceryListController(String itemName, int quantity, GroceryListController groceryList) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.groceryList = groceryList;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public GroceryListController getGroceryList() { return groceryList; }
    public void setGroceryList(GroceryListController groceryList) { this.groceryList = groceryList; }

    @Override
    public String toString() {
        return "GroceryListItem{" +
                "id=" + id +
                ", itemName='" + itemName + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}