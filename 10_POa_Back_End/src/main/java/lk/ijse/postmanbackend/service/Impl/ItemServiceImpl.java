package lk.ijse.postmanbackend.service.Impl;

import lk.ijse.postmanbackend.dto.ItemDTO;
import lk.ijse.postmanbackend.entity.Customer;
import lk.ijse.postmanbackend.entity.Item;
import lk.ijse.postmanbackend.repository.ItemRepo;
import lk.ijse.postmanbackend.service.ItemService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepo itemRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public void saveItem(ItemDTO itemDTO) {
        // Convert DTO to Entity and save
//        itemRepo.save(new Item(
//                itemDTO.getId(),
//                itemDTO.getName(),
//                itemDTO.getPrice(),
//                itemDTO.getQuantity()
//        ));
        if(itemDTO==null){
            throw new NullPointerException("Not supported yet.");

        }
        itemRepo.save(modelMapper.map(itemDTO, Item.class));
    }

    @Override
    public void updateItem(ItemDTO itemDTO) {
        // Save works as update if ID exists
//        itemRepo.save(new Item(
//                itemDTO.getId(),
//                itemDTO.getName(),
//                itemDTO.getPrice(),
//                itemDTO.getQuantity()
//        ));
        if(itemDTO==null){
            throw new NullPointerException("Not supported yet.");

        }
       itemRepo.save(modelMapper.map(itemDTO, Item.class));
    }



    @Override
    public void deleteItem(String id) {
        itemRepo.deleteById(id);
    }

    @Override
    public List<ItemDTO> getAllItems() {
        List<Item> itemList = itemRepo.findAll();
        List<ItemDTO> dtoList = new ArrayList<>();

        for (Item item : itemList) {
            dtoList.add(new ItemDTO(
                    item.getId(),
                    item.getName(),
                    item.getPrice(),
                    item.getQuantity()
            ));
        }

        return dtoList;
    }


    // Get current stock of an item
    public int getItemStock(String itemId) {
        return itemRepo.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found: " + itemId))
                .getQuantity();
    }

    // Reduce stock after order
    public void reduceStock(String itemId, int qty) {
        Item item = itemRepo.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found: " + itemId));
        if (qty > item.getQuantity()) {
            throw new RuntimeException("Insufficient stock for item: " + itemId);
        }
        item.setQuantity(item.getQuantity() - qty);
        itemRepo.save(item);
    }

    // Get item price
    public double getItemPrice(String itemId) {
        return itemRepo.findById(itemId)
                .map(item -> item.getPrice())
                .orElseThrow(() -> new RuntimeException("Item not found with ID: " + itemId));
    }


}
