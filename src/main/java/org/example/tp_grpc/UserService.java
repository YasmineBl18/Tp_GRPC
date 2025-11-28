package org.example.tp_grpc;

import io.grpc.stub.StreamObserver;
import proxy.UserOuterClass;
import proxy.UserGrpc;  // IMPORTANT : la vraie classe générée

public class UserService extends UserGrpc.UserImplBase {
    @Override
    public void login(UserOuterClass.LoginRequest request,
                      StreamObserver<UserOuterClass.LoginResponse> responseObserver) {

        String username = request.getUsername();
        String password = request.getPassword();

        UserOuterClass.LoginResponse.Builder response =
                UserOuterClass.LoginResponse.newBuilder();

        // Vérification du login
        if (username.equals("Yasmine") && password.equals("1234")) {
            response.setIdResponse(0)
                    .setMsgResponse("SUCCES");
        } else {
            response.setIdResponse(100)
                    .setMsgResponse("INCORRECT");
        }

        responseObserver.onNext(response.build());
        responseObserver.onCompleted();
    }
}