package lk.ijse.postmanbackend.controller;

import jakarta.validation.Valid;
import lk.ijse.postmanbackend.dto.ItemDTO;
import lk.ijse.postmanbackend.service.ItemService;
import lk.ijse.postmanbackend.util.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("api/v1/item")
public class ItemController {

    private final ItemService itemService;


    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    // save
    @PostMapping
    public ResponseEntity<APIResponse<String>> saveItem(
            @RequestBody @Valid ItemDTO itemDTO) {

        itemService.saveItem(itemDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new APIResponse<>(201, "Item Saved Successfully", null));
    }

    // update
    @PutMapping
    public ResponseEntity<APIResponse<String>> updateItem(
            @RequestBody @Valid ItemDTO itemDTO) {

        itemService.updateItem(itemDTO);

        return ResponseEntity.ok(
                new APIResponse<>(200, "Item Updated Successfully", null));
    }

    // delete
    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteItem(
            @PathVariable String id) {

        itemService.deleteItem(id);

        return ResponseEntity.ok(
                new APIResponse<>(200, "Item Deleted Successfully", null));
    }

    // get all
    @GetMapping
    public ResponseEntity<APIResponse<List<ItemDTO>>> getAllItems() {

        List<ItemDTO> items = itemService.getAllItems();

        return ResponseEntity.ok(
                new APIResponse<>(200, "Item List Retrieved Successfully", items));
    }
}
