package com.luiz.padaria.dto;

import lombok.Data;

import java.util.List;

@Data
public class CompraRequestDTO {
    private Long usuarioId;
    private List<Long> produtosIds;
}
