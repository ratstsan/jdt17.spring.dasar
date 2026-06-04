package com.indivaragroup.jdt17.spring.dasar.exam;

import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;
import org.springframework.beans.factory.annotation.Qualifier;

public class DistributionService {

    private final Warehouse warehouse;
    private final Sales salesOne;
    private final Sales salesTwo;
    private final Sales salesThree;
    private final Sales salesFour;
    private final Sales salesFive;

    //inject 1 gudang dan 5 sales berdasarkan qualifikasinya masing masing
    public DistributionService(
            Warehouse warehouse,
            @Qualifier("motorcycleOne") Sales salesOne,
            @Qualifier("motorcycleTwo") Sales salesTwo,
            @Qualifier("motorcycleThree") Sales salesThree,
            @Qualifier("carOne") Sales salesFour,
            @Qualifier("carTwo") Sales salesFive
    ){
        this.warehouse = warehouse;
        this.salesOne = salesOne;
        this.salesTwo = salesTwo;
        this.salesThree = salesThree;
        this.salesFour = salesFour;
        this.salesFive = salesFive;
    }

    public void itemDistribution(){
        Sales[] salesList = {salesOne, salesTwo, salesThree, salesFour, salesFive};

        for(Sales sales : salesList){
            //logika kurangi gudang stok sebanyak 50
            warehouse.stockMinus(50);

            System.out.printf("[DISTRIBUSI] Sales: %-5s | Wilayah: %s | Kendaraan: %-5s | Gudang: %s (stok: %d)\n",
                    sales.getName(), sales.getRegion(), sales.getVehicleType(),
                    warehouse.getWarehouseName(), warehouse.getItemStock());
        }

        //tampilkan sisa stok akhir
        System.out.println("\n[Remaining Stock]" + warehouse.getWarehouseName()+":"+ warehouse.getItemStock()+" unit");
    }
}
