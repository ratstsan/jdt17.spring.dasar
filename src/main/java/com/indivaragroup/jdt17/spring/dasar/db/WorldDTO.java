package com.indivaragroup.jdt17.spring.dasar.db;

public class WorldDTO {
    private String name;

    public WorldDTO() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "WorldDTO{name='" + name + "'}";
    }
}