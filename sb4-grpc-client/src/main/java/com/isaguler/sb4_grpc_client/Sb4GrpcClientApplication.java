package com.isaguler.sb4_grpc_client;

import com.isaguler.warehouse.WarehouseInfoServiceGrpc;
import com.isaguler.warehouse.WarehouseRequest;
import com.isaguler.warehouse.WarehouseResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.ImportGrpcClients;

@SpringBootApplication
@ImportGrpcClients(target = "warehouse", types = WarehouseInfoServiceGrpc.WarehouseInfoServiceBlockingStub.class)
public class Sb4GrpcClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(Sb4GrpcClientApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(WarehouseInfoServiceGrpc.WarehouseInfoServiceBlockingStub stub) {
        return args -> {
            WarehouseRequest request = WarehouseRequest.newBuilder().setId(1L).build();

            WarehouseResponse warehouseResponse = stub.getByBookId(request);

            System.out.println("warehouseRequest : " + request);
            System.out.println("----------------------------------------");
            System.out.println("warehouseResponse : " + warehouseResponse);
        };
    }

}
