package com.grpc.server.service;

import com.grpc.server.GreeterGrpc.GreeterImplBase;

import org.springframework.stereotype.Service;

import com.grpc.server.HelloRequest;
import com.grpc.server.HelloResponse;

import io.grpc.stub.StreamObserver;

@Service
public class GreeterService extends GreeterImplBase {
     @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {
        String name = request.getName();
        String message = "Hello, " + name + "!";
        HelloResponse response = HelloResponse.newBuilder().setMessage(message).build();
        // Send the response
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
