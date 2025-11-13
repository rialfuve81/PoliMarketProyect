package com.co.polimarket.connection;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.FirestoreOptions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

@Configuration
public class FirebaseConnection {
    @Bean
    public Firestore firestore() throws IOException {
        Firestore bd;
        InputStream serviceAccount = FirebaseConnection.class.getResourceAsStream("/firebase/firebase_connect.json");

        if (serviceAccount == null) {
            throw new IOException("No se encontró el archivo firebase_connect.json en resources/firebase");
        }
        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseApp.initializeApp(options);
            System.out.println("🔥 Firebase inicializado correctamente.");
        }
        return FirestoreClient.getFirestore();
    }
}
