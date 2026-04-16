package com.dto.service;

import com.dto.ProductoRequestDTO;
import com.dto.ProductoResponseDTO;
import java.time.LocalDateTime;
import com.dto.entity.Producto;

import org.springframework.stereotype.Service;

@Service
public class ProductoServiceMapeo implements ProductoService {

    @Override
    public ProductoResponseDTO crearProducto(ProductoRequestDTO requestDTO) {

        // DTO -> ENTITY
        Producto producto = new Producto();
        producto.setNombre(requestDTO.getNombre());
        producto.setDescripcion(requestDTO.getDescripcion());
        producto.setPrecio(requestDTO.getPrecio());
        producto.setStock(requestDTO.getStock());
        producto.setCodigoSKU(requestDTO.getCodigoSKU());
        producto.setFechaRegistro(LocalDateTime.now());

        producto.setId(1L);

        // ENTITY -> RESPONSE DTO
        ProductoResponseDTO responseDTO = new ProductoResponseDTO();
        responseDTO.setId(producto.getId());
        responseDTO.setNombre(producto.getNombre());
        responseDTO.setPrecio(producto.getPrecio());
        responseDTO.setStock(producto.getStock());
        responseDTO.setCodigoSKU(producto.getCodigoSKU());
        responseDTO.setFechaRegistro(producto.getFechaRegistro());

        if (producto.getStock() == 0) {
            responseDTO.setEstadoStock("SIN STOCK");
        } else if (producto.getStock() < 10) {
            responseDTO.setEstadoStock("STOCK BAJO");
        } else {
            responseDTO.setEstadoStock("DISPONIBLE");
        }

        return responseDTO;
    }
}