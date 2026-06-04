package com.indivaragroup.jdt17.spring.dasar.exam.service;

public class SalesMotorcycle implements Sales {
    private String name;
    private String region;

    public SalesMotorcycle(String name, String region){
        this.name = name;
        this.region = region;
    }

    @Override
    public String getName(){return name;}
    @Override
    public String getRegion(){return region;}
    @Override
    public String getVehicleType(){return "Motorcycle";}
}
