package edu.icet.service.impl;


import edu.icet.model.Item;

import edu.icet.repository.ItemRepository;
import edu.icet.service.ItemService;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;


    @Override
    public boolean addItem(Item item) {
        return itemRepository.addItem(item);
    }

//    @Override
//    public void updateItem(ItemDto dto) {
//
//    }
//
//    @Override
//    public void deleteItem(Integer id) {
//
//    }
//
//    @Override
//    public ItemDto searchItem(Integer id) {
//
//    }

    @Override
    public List<Item> getAll() {
        return itemRepository.getAll();

    }
}

