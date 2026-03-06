package com.moto.moto.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;


public class InventoryRequestDTO {
    @NotBlank(message ="El nombre es obligatorio")
    private String name;
    @Positive
    private int cantidad;
    @NotBlank
    private String marca;
    @NotBlank
    private String modelo;

    
    public String getName() {
        return name;
    }
    public int getCantidad() {
        return cantidad;
    }
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }

    
}
