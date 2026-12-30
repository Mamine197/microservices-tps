package ma.projet.grpc.controllers;

import io.grpc.stub.StreamObserver;
import ma.projet.grpc.services.CompteService;
import ma.projet.grpc.stubs.*;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.stream.Collectors;

@GrpcService
public class CompteServiceImpl extends CompteServiceGrpc.CompteServiceImplBase {
    private final CompteService compteService;

    public CompteServiceImpl(CompteService compteService) {
        this.compteService = compteService;
    }

    @Override
    public void allComptes(GetAllComptesRequest request, StreamObserver<GetAllComptesResponse> responseObserver) {
        var comptes = compteService.findAllComptes().stream()
                .map(c -> Compte.newBuilder()
                        .setId(c.getId())
                        .setSolde(c.getSolde())
                        .setDateCreation(c.getDateCreation())
                        .setType(TypeCompte.valueOf(c.getType()))
                        .build())
                .collect(Collectors.toList());
        responseObserver.onNext(GetAllComptesResponse.newBuilder().addAllComptes(comptes).build());
        responseObserver.onCompleted();
    }

    @Override
    public void compteById(GetCompteByIdRequest request, StreamObserver<GetCompteByIdResponse> responseObserver) {
        var c = compteService.findCompteById(request.getId());
        if (c != null) {
            var grpcCompte = Compte.newBuilder()
                    .setId(c.getId())
                    .setSolde(c.getSolde())
                    .setDateCreation(c.getDateCreation())
                    .setType(TypeCompte.valueOf(c.getType()))
                    .build();
            responseObserver.onNext(GetCompteByIdResponse.newBuilder().setCompte(grpcCompte).build());
        } else {
            responseObserver.onError(new Throwable("Compte non trouvé"));
        }
        responseObserver.onCompleted();
    }

    @Override
    public void totalSolde(GetTotalSoldeRequest request, StreamObserver<GetTotalSoldeResponse> responseObserver) {
        var comptes = compteService.findAllComptes();
        int count = comptes.size();
        float sum = 0;
        for (var c : comptes) sum += c.getSolde();
        float average = count > 0 ? sum / count : 0;

        SoldeStats stats = SoldeStats.newBuilder().setCount(count).setSum(sum).setAverage(average).build();
        responseObserver.onNext(GetTotalSoldeResponse.newBuilder().setStats(stats).build());
        responseObserver.onCompleted();
    }

    @Override
    public void saveCompte(SaveCompteRequest request, StreamObserver<SaveCompteResponse> responseObserver) {
        var req = request.getCompte();
        var entity = new ma.projet.grpc.entities.Compte(null, req.getSolde(), req.getDateCreation(), req.getType().name());
        var saved = compteService.saveCompte(entity);

        var grpcCompte = Compte.newBuilder()
                .setId(saved.getId())
                .setSolde(saved.getSolde())
                .setDateCreation(saved.getDateCreation())
                .setType(TypeCompte.valueOf(saved.getType()))
                .build();
        responseObserver.onNext(SaveCompteResponse.newBuilder().setCompte(grpcCompte).build());
        responseObserver.onCompleted();
    }
}
