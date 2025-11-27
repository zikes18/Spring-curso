package br.com.senai.jseries.service;

public interface IConverteDados {
    <T> T obterdados(String json,Class<T> classe);

}
