package com.distribuidoramx.crmdistribuidora.infrastructure.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private int status;
    private String mensaje;
    private T data;
}