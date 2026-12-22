//This class represents the actual lost/found item.
package com.back2u.model;

public class Item
{
    private int itemId;
    private String itemName;
    private String category;
    private String description;

    public Item(int itemId, String itemName, String category, String description)
    {
        this.itemId=itemId;
        this.itemName=itemName;
        this.category=category;
        this.description=description;
    }

    public void setItemId(int newItemId)
    {
        itemId=newItemId;
    }

    public int getItemId()
    {
        return itemId;
    }


    public void setItemName(String newItemName)
    {
        itemName=newItemName;
    }

    public String getItemName()
    {
        return itemName;
    }

    public void setCategory(String newCategory)
    {
        category=newCategory;
    }

    public String getCategory()
    {
        return category;
    }

    public void setDescription(String newDescription)
    {
        description=newDescription;
    }

    public String getDescription()
    {
        return description;
    }

    public String toString()
    {
        return "Item ID: " + itemId + "\n" + "Item Name: " + itemName + "\n" + "Category: " + category + "\n" + "Description: " + description + "\n";
    }
}