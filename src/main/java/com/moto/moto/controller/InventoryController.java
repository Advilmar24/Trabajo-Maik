package com.moto.moto.controller;

import java.util.List;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.moto.moto.dto.InventoryRequestDTO;
import com.moto.moto.dto.InventoryResponseDTO;
import com.moto.moto.dto.MenssageResponseDTO;
import com.moto.moto.service.InventorySerivice;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/v1/moto")

public class InventoryController {
    
    private final InventorySerivice inventoryService;

    public InventoryController (InventorySerivice inventoryService){
        this.inventoryService = inventoryService;
    }

    @PostMapping()
    public ResponseEntity<InventoryResponseDTO> createItem(@Valid @RequestBody InventoryRequestDTO inventoryRequestDTO){
        InventoryResponseDTO response = inventoryService.createItem(inventoryRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping()
    public ResponseEntity<List<InventoryResponseDTO>> getItem(){
        List<InventoryResponseDTO> response = inventoryService.getItem();
        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryResponseDTO> updateItem(@PathVariable Long id, @RequestBody InventoryRequestDTO inventoryRequestDTO) {
        InventoryResponseDTO response = inventoryService.updateItems(id, inventoryRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MenssageResponseDTO> deleteItem(@PathVariable Long id){
        MenssageResponseDTO response = inventoryService.deleteItem(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
