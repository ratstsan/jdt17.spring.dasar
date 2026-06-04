package com.indivaragroup.jdt17.spring.dasar.db;

import lombok.Data;

@Data // <-- Annotation ini otomatis bikinin Getter, Setter, dan toString
public class HelloDTO {
    private String message;
}