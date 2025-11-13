package com.co.polimarket.salesperson;

import com.google.cloud.firestore.annotation.Exclude;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Salesperson {
    @NotBlank(message = "El tipo de documento es obligatorio")
    private String tipo_documento;
    @NotBlank(message = "El número de documento es obligatorio")
    private String numero_documento;
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El formato del correo no es válido")
    @Exclude
    @NotBlank(message = "El email es obligatorio")
    private String email;
    @NotBlank(message = "El password es obligatorio")
    private String password;
    private String token;
    private String estado_autorizacion;
    private String fecha_registro;
}
