package com.moto.moto.repository;

import org.springframework.stereotype.Repository;

@Repository
public class InventoryRepository {
    
    public static final String INSERT_ITEM = " INSERT INTO moto  (name, cantidad, marca, modelo) values (?,?,?,?)";
    
    public static final String GET_ITEM = "SELECT * FROM moto";

    public static final String UPDATE_ITEM = "UPDATE moto SET name = ?, cantidad = ?, marca = ?, modelo = ? WHERE id = ?";

    public static final String DELETE_ITEM = "DELETE FROM moto where id = ?"; 
}
