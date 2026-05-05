package com.api.users.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateDto {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "El nombre no puede superar 120 caracteres")
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 120, message = "El apellido no puede superar 120 caracteres")
    private String lastName;

    @NotBlank(message = "El correo electronico es obligatorio")
    @Email(message = "El correo electronico no tiene un formato valido")
    @Size(max = 150, message = "El correo electronico no puede superar 150 caracteres")
    private String email;

    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(max = 60, message = "El nombre de usuario no puede superar 60 caracteres")
    private String username;

    @Size(max = 30, message = "El telefono no puede superar 30 caracteres")
    private String phone;

    private Long companyId;

    @NotBlank(message = "El rol es obligatorio")
    @Size(max = 50, message = "El rol no puede superar 50 caracteres")
    private String role;

    private Boolean active;
}
