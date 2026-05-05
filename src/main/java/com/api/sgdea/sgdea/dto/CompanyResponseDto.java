package com.api.sgdea.sgdea.dto;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyResponseDto {

    private Long id;
    private String name;
    private String nit;
    private String address;
    private String phone;
    private String email;
    private String logoFileName;
    private String logoContentType;
    private Long logoSize;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
