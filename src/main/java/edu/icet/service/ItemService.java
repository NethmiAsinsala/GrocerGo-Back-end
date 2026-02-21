package edu.icet.service;


import edu.icet.model.Item;

import java.util.List;

public interface ItemService {
    boolean addItem(Item item);

//    void updateItem(ItemDto dto);
//
//    void deleteItem(Integer id);
//
//    ItemDto searchItem(Integer id);

    List<Item> getAll();
}
