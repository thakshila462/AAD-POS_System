package lk.ijse.postmanbackend.service;

import lk.ijse.postmanbackend.dto.CustomerDTO;
import lk.ijse.postmanbackend.dto.ItemDTO;

import java.util.List;

public interface ItemService {
    public void  saveItem(ItemDTO itemDTO);
    public  void updateItem(ItemDTO itemDTO);
    public void  deleteItem(String id );

    List<ItemDTO> getAllItems();
}
