package com.moto.moto.service;


import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.moto.moto.constans.MenssageConstans;
import com.moto.moto.dto.InventoryRequestDTO;
import com.moto.moto.dto.InventoryResponseDTO;
import com.moto.moto.dto.MenssageResponseDTO;
import com.moto.moto.repository.InventoryRepository;

@Service
@Transactional
public class InventorySerivice {

    private JdbcTemplate jdbcTemplate;

    public InventorySerivice(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<InventoryResponseDTO> itemMapper = (rs, rowNum) ->{

        InventoryResponseDTO inventoryResponseDTO = new InventoryResponseDTO();

        inventoryResponseDTO.setId(rs.getLong("id"));
        inventoryResponseDTO.setName(rs.getString("name"));
        inventoryResponseDTO.setCantidad(rs.getInt("cantidad"));
        inventoryResponseDTO.setMarca(rs.getString("marca"));
        inventoryResponseDTO.setModelo(rs.getString("modelo"));

        return inventoryResponseDTO;
    };

    public InventoryResponseDTO createItem(InventoryRequestDTO inventoryRequestDTO){
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection ->{

            PreparedStatement preparedStatement = connection.prepareStatement(
                InventoryRepository.INSERT_ITEM,
                Statement.RETURN_GENERATED_KEYS);

                preparedStatement.setString(1, inventoryRequestDTO.getName());
                preparedStatement.setInt(2, inventoryRequestDTO.getCantidad());
                preparedStatement.setString(3, inventoryRequestDTO.getMarca());
                preparedStatement.setString(4, inventoryRequestDTO.getModelo());

                return preparedStatement;
        },keyHolder);

        InventoryResponseDTO response = new InventoryResponseDTO();
        response.setId(keyHolder.getKey().longValue());
        response.setName(inventoryRequestDTO.getName());
        response.setCantidad(inventoryRequestDTO.getCantidad());
        response.setMarca(inventoryRequestDTO.getMarca());
        response.setModelo(inventoryRequestDTO.getModelo());

        return response;
    }

    public List<InventoryResponseDTO> getItem(){
        return jdbcTemplate.query(InventoryRepository.GET_ITEM, itemMapper);
    }
    
    public InventoryResponseDTO updateItems(Long id,  InventoryRequestDTO inventoryRequestDTO){
        jdbcTemplate.update(InventoryRepository.UPDATE_ITEM,
            inventoryRequestDTO.getName(),
            inventoryRequestDTO.getCantidad(),
            inventoryRequestDTO.getMarca(),
            inventoryRequestDTO.getModelo(),
            id
        );
        InventoryResponseDTO response = new InventoryResponseDTO();
        response.setId(id);
        response.setName(inventoryRequestDTO.getName());
        response.setCantidad(inventoryRequestDTO.getCantidad());
        response.setMarca(inventoryRequestDTO.getMarca());
        response.setModelo(inventoryRequestDTO.getModelo());

        return response;
    }

    public MenssageResponseDTO deleteItem(Long id){
        jdbcTemplate.update(InventoryRepository.DELETE_ITEM,id);
        MenssageResponseDTO response = new MenssageResponseDTO();
        response.setMenssage(MenssageConstans.MENSSAGE_RESPONSE_DELETE_ITEM);
        return response;
    }
}
