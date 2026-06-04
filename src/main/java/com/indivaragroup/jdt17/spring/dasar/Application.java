package com.indivaragroup.jdt17.spring.dasar;

import com.indivaragroup.jdt17.spring.dasar.exam.DistributionService;
import com.indivaragroup.jdt17.spring.dasar.exam.configuration.DistributionConfiguration;
import org.springframework.boot.CommandLineRunner; // 1. IMPORT INI
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Application implements CommandLineRunner { // 2. TAMBAHKAN IMPLEMENTS

    public static void main(String[] args) {
        // Biarkan main method HANYA menjalankan ini.
        // Spring Boot akan otomatis memanggil fungsi run() di bawah setelah dia siap.
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        // 3. SEMUA LOGIKA KAMU DIPINDAHKAN KE SINI
//
//        System.out.println("=== APLIKASI SPRING BERHASIL DIJALANKAN ===");
//
//        // --- 1. JDT Configuration ---
//        var context = new AnnotationConfigApplicationContext(JDTConfiguration.class);
//        System.out.println("JDT Config: " + context.getBean("getInitialConfiguration"));
//        context.close();
//
//        // --- 2. Singleton Pattern ---
//        var db1 = DatabaseConfiguration.getInstance();
//        var db2 = DatabaseConfiguration.getInstance();
//        System.out.println("database - 1 == " + db1);
//        System.out.println("database - 2 == " + db2);
//
//        // --- 3. Bean Configuration ---
//        var contextBean = new AnnotationConfigApplicationContext(BeanConfiguration.class);
//        WorldDTO worldDTO = contextBean.getBean("world", WorldDTO.class);
//        System.out.println("Bean World: " + worldDTO);
//        contextBean.close();
//
//        // --- 4. Duplicate Bean ---
//        var contextDuplicateBean = new AnnotationConfigApplicationContext(DuplicateBeanConfiguration.class);
//        HelloDTO foo1 = contextDuplicateBean.getBean("foo1", HelloDTO.class);
//        HelloDTO foo2 = contextDuplicateBean.getBean("foo2", HelloDTO.class);
//        System.out.println("Duplicate 1: " + foo1);
//        System.out.println("Duplicate 2: " + foo2);
//        contextDuplicateBean.close();
//
//        // --- 5. Primary Bean ---
//        var contextPrimaryBean = new AnnotationConfigApplicationContext(PrimaryBeanConfiguration.class);
//        WorldDTO world1 = contextPrimaryBean.getBean("world1", WorldDTO.class);
//        WorldDTO world2 = contextPrimaryBean.getBean("world2", WorldDTO.class);
//        System.out.println("Primary World 1: " + world1);
//        System.out.println("Primary World 2: " + world2);
//
//        // Pembuktian @Primary
//        WorldDTO yangUtama = contextPrimaryBean.getBean(WorldDTO.class);
//        System.out.println("Yang otomatis terpilih (@Primary): " + yangUtama);
//        contextPrimaryBean.close();
//
//        // --- 6. PEMBUKTIAN @DEPENDSON ---
//        System.out.println("\n--- Menguji @DependsOn ---");
//        var contextDependsOn = new AnnotationConfigApplicationContext(
//                DependsOnConfiguration.class
//        );
//
//        // Kita ambil bean "foo" yang tadi kita buat
//        HelloDTO foo = contextDependsOn.getBean("foo", HelloDTO.class);
//        System.out.println("Bean foo berhasil diambil: " + foo);
//
//        contextDependsOn.close();

        System.out.println("\n--- Starting Warehouse Distribution ---");

        //load context dari DistribusiConfiguration
        var context = new AnnotationConfigApplicationContext(DistributionConfiguration.class);

        //ambil service bean
        DistributionService service = context.getBean(DistributionService.class);

        //jalankan perintah distribusi barang
        service.itemDistribution();

        context.close();
    }
}