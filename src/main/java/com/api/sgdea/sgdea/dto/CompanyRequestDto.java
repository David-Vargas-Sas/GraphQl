package com.api.sgdea.sgdea.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyRequestDto {

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(max = 150, message = "El nombre no puede superar 150 caracteres")
    private String name;

    @NotBlank(message = "El NIT de la empresa es obligatorio")
    @Size(max = 30, message = "El NIT no puede superar 30 caracteres")
    private String nit;

    @Size(max = 200, message = "La direccion no puede superar 200 caracteres")
    private String address;

    @Size(max = 30, message = "El telefono no puede superar 30 caracteres")
    private String phone;

    @Email(message = "El correo electronico no tiene un formato valido")
    @Size(max = 120, message = "El correo electronico no puede superar 120 caracteres")
    private String email;

    private Boolean active;
}
