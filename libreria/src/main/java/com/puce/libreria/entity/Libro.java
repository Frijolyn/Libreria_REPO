package com.puce.libreria.entity;

import jakarta.persistence.*;
// Importaciones para las validaciones con expresiones regulares
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "libros")
public class Libro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String title;

    private String editorial;
    private String genero;
    private int numero_paginas;

    // ==========================================
    // NUEVOS ATRIBUTOS CON VALIDACIÓN
    // ==========================================

    // ISBN: Exactamente 13 números (0-9)
    @NotBlank(message = "El ISBN es obligatorio")
    @Pattern(regexp = "^[0-9]{13}$", message = "El ISBN debe tener exactamente 13 números")
    private String isbn;

    // Año: Debe empezar con 19 o 20, seguido de 2 números (Ej: 1999, 2024)
    @NotBlank(message = "El año de publicación es obligatorio")
    @Pattern(regexp = "^(19|20)[0-9]{2}$", message = "Ingrese un año válido de 4 dígitos (ej. 1999 o 2024)")
    private String anioPublicacion;

    // Idioma: Solo letras (con tildes y ñ), mínimo 3 caracteres, máximo 30
    @NotBlank(message = "El idioma es obligatorio")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{3,30}$", message = "Solo letras, entre 3 y 30 caracteres")
    private String idioma;
}