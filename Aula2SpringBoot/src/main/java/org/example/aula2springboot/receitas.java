package org.example.aula2springboot;

public record receitas(
        String nome,
        String categoria,
        int minutos,
        boolean vegetariana) {}