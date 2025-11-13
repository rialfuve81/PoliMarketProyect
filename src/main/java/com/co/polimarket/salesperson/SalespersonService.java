package com.co.polimarket.salesperson;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;

@Service
public class SalespersonService {
    private static final String COLLECTION_NAME = "vendedor";
    private SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
    private final Firestore firestore;

    @Autowired
    public SalespersonService(Firestore firestore) {
        this.firestore = firestore;
    }
    public SalespersonDTO createSalesperson(Salesperson salesperson){
        SalespersonDTO salespersonDTO = new SalespersonDTO();
        salesperson.setToken(UUID.randomUUID().toString());
        salesperson.setEstado_autorizacion("Autorizado");
        salesperson.setFecha_registro(formatter.format(new Date()));
        DocumentReference docRef = firestore.collection(COLLECTION_NAME).document(salesperson.getEmail());
        ApiFuture<WriteResult> result = docRef.set(salesperson);
        salespersonDTO.setUsername(salesperson.getEmail());
        salespersonDTO.setPassword(salesperson.getPassword());
        salespersonDTO.setToken(salesperson.getToken());
        salespersonDTO.setEstado_autorizacion(salesperson.getEstado_autorizacion());
        return salespersonDTO;
    }

    @SneakyThrows
    public Salesperson login(SalespersonDTO salesDTO) throws ExecutionException, InterruptedException {
        DocumentReference docRef = firestore.collection(COLLECTION_NAME).document(salesDTO.getUsername());
        ApiFuture<DocumentSnapshot> future = docRef.get();
        DocumentSnapshot document = future.get();
        System.out.println("CONSULTAR REGISTRO");
        if (document.exists()) {
            Salesperson salesperson = document.toObject(Salesperson.class);
            if (salesDTO.getPassword().equals(salesperson.getPassword()) && salesDTO.getToken().equals(salesperson.getToken())){
                return salesperson;
            }
        }
        return null;
    }
}
