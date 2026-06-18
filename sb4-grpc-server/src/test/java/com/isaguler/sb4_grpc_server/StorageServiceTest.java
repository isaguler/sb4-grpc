package com.isaguler.sb4_grpc_server;

import com.isaguler.warehouse.WarehouseInfoServiceGrpc;
import com.isaguler.warehouse.WarehouseRequest;
import com.isaguler.warehouse.WarehouseResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.grpc.test.autoconfigure.AutoConfigureTestGrpcTransport;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.grpc.client.ImportGrpcClients;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@AutoConfigureTestGrpcTransport
@ImportGrpcClients(types = WarehouseInfoServiceGrpc.WarehouseInfoServiceBlockingStub.class)
public class StorageServiceTest {

    @Autowired
    private WarehouseInfoServiceGrpc.WarehouseInfoServiceBlockingStub stub;

    @Test
    public void getByBookIdTest(){
        WarehouseRequest request = WarehouseRequest.newBuilder().setId(100L).build();

        WarehouseResponse warehouseResponse = this.stub.getByBookId(request);

        assertNotNull(warehouseResponse);
        assertEquals(97L, warehouseResponse.getCount());
        assertEquals(5L, warehouseResponse.getDiscountAmount());
    }

}
