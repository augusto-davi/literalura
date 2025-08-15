package com.alura.literalura.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConversorDados implements IConversorDados {
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T obtainData(String json, Class<T> anyClass) {
        try {
            return objectMapper.readValue(json, anyClass);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Não foi possível processar o JSON. ", e);
        }
    }
}
