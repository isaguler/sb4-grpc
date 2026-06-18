package com.isaguler.sb4_grpc_server;

import com.isaguler.sb4_grpc_server.repository.DiscountRepository;
import com.isaguler.sb4_grpc_server.repository.StorageRepository;
import com.isaguler.warehouse.WarehouseInfoServiceGrpc;
import com.isaguler.warehouse.WarehouseRequest;
import com.isaguler.warehouse.WarehouseResponse;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class StorageService extends WarehouseInfoServiceGrpc.WarehouseInfoServiceImplBase {

    private final DiscountRepository discountRepository;
    private final StorageRepository storageRepository;

    public StorageService(DiscountRepository discountRepository, StorageRepository storageRepository) {
        this.discountRepository = discountRepository;
        this.storageRepository = storageRepository;
    }

    @Override
    public void getByBookId(WarehouseRequest request, StreamObserver<WarehouseResponse> responseObserver) {
        System.out.println("warehouseRequest : " + request);

        DiscountRepository.Discount discount = discountRepository.findByBookId(request.getId());
        StorageRepository.Storage storage = storageRepository.findByBookId(request.getId());

        WarehouseResponse response = WarehouseResponse.newBuilder()
                .setDiscountAmount(discount.discountAmount().longValue())
                .setCount(storage.count())
                .build();

        responseObserver.onNext(response);

        responseObserver.onCompleted();
    }
}
