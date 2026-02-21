package edu.icet.controller;


import edu.icet.model.Item;
import edu.icet.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/item")
@RequiredArgsConstructor
@CrossOrigin
public class ItemController {

    private final ItemService itemService;

    @PostMapping("/add-item")
    public boolean addItem(@RequestBody Item item){
        return itemService.addItem(item);
    }

//    @PutMapping("/update-item")
//    public void updateItem(@RequestBody ItemDto dto){
//        itemService.updateItem(dto);
//    }
//
//    @DeleteMapping("/delete-item/{id}")
//    public void deleteItem(@PathVariable Integer id){
//        itemService.deleteItem(id);
//    }
//
//    @GetMapping("/search-item/{id}")
//    public ItemDto searchItem(@PathVariable Integer id){
//        return itemService.searchItem(id);
//    }

    @GetMapping("/get-all")
    public List<Item> getAll(){
        return itemService.getAll();
    }
}

