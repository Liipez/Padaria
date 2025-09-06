package com.luiz.padaria.exceptions;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message){
        super(message);
    }

    public ResourceNotFoundException(Long id){
        super("Recurso mão encontrado com ID:" + id);
    }
}
