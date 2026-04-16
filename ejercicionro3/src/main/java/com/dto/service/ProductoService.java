package com.dto.service;

import com.dto.ProductoRequestDTO;
import com.dto.ProductoResponseDTO;

public interface ProductoService {
    ProductoResponseDTO crearProducto(ProductoRequestDTO requestDTO);
}
