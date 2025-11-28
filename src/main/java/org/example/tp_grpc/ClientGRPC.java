package org.example.tp_grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import proxy.UserGrpc;
import proxy.UserOuterClass;

public class ClientGRPC {
    public static void main(String[] args) {

        // 1. Création du canal
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9082)
                .usePlaintext()
                .build();

        // 2. Création du stub (client)
        UserGrpc.UserBlockingStub userStub = UserGrpc.newBlockingStub(channel);

        // 3. Construire la requête
        UserOuterClass.LoginRequest login = UserOuterClass.LoginRequest
                .newBuilder()
                .setUsername("GRPC")
                .setPassword("GRPC")
                .build();

        // 4. Envoyer la requête et recevoir la réponse
        UserOuterClass.LoginResponse response = userStub.login(login);

        // 5. Afficher la réponse
        System.out.println("Réponse du serveur : " + response.getMsgResponse());

        // 6. Fermer le canal
        channel.shutdown();
    }
}
