package com.indivaragroup.jdt17.spring.dasar.exam.model;

//mendefinisikan gudang

public class Warehouse {
    private String warehouseName;
    private int itemStock;

    public Warehouse(String warehouseName, int itemStock){
        this.warehouseName = warehouseName;
        this.itemStock = itemStock;
    }

    public String getWarehouseName(){return warehouseName;}
    public int getItemStock(){return itemStock;}

    //method pengurangan stok #bonus
    public void stockMinus(int total){
        this.itemStock -= total;
    }
}
