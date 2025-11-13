package com.co.polimarket.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private String id_proveedor;
    private String nombre_producto;
    private String precio_unitario;
    private int stock;
}
