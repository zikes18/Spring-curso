package br.com.senai.jseries.service;

// Nivel mais alto de abstração
// Interfaces genéricas
public interface IConverteDados {
    <T> T obterDados(String json,Class<T> classe);
}