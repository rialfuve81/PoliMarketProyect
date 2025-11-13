package com.co.polimarket.product;

import com.co.polimarket.customer.Customer;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final Firestore firestore;
    private static final String COLLECTION_NAME = "producto";
    public List<Product> listProduct() throws ExecutionException, InterruptedException {
        List<Product> listProduct = new ArrayList<>();
        CollectionReference customerRef = firestore.collection(COLLECTION_NAME);
        ApiFuture<QuerySnapshot> future = customerRef.get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        for (QueryDocumentSnapshot doc : documents) {
            Product product = doc.toObject(Product.class);
            listProduct.add(product);
        }
        return listProduct;
    }
}
