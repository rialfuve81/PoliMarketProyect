package com.co.polimarket.customer;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    private String nombre_cliente;
    private String tipo_documento;
    private String numero_documento;
    private String telefono;
    private String direccion;
}
