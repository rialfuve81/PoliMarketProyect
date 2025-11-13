package com.co.polimarket.customer;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final Firestore firestore;
    private static final String COLLECTION_NAME = "cliente";
    @SneakyThrows
    public List<Customer> listCustomer() throws ExecutionException, InterruptedException {
        List<Customer> listCustomer = new ArrayList<>();
        CollectionReference customerRef = firestore.collection(COLLECTION_NAME);
        ApiFuture<QuerySnapshot> future = customerRef.get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        for (QueryDocumentSnapshot doc : documents) {
            Customer customer = doc.toObject(Customer.class);
            listCustomer.add(customer);
        }
        return listCustomer;
    }
}
