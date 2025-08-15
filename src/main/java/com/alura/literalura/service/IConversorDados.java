package com.alura.literalura.service;

public interface IConversorDados {
    <T> T obtainData(String json, Class<T> anyClass);
}
