package com.example.workerapp;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseHelper {

    private final DatabaseReference usersRef;
    private final DatabaseReference workersRef;

    public FirebaseHelper() {
        FirebaseDatabase db = FirebaseDatabase.getInstance();
        usersRef = db.getReference("users");
        workersRef = db.getReference("workers");
    }

    // 🔐 LOGIN
    public void login(String username, String password, String accountType, LoginCallback callback) {

        DatabaseReference ref = accountType.equalsIgnoreCase("worker")
                ? workersRef
                : usersRef;

        ref.addListenerForSingleValueEvent(new com.google.firebase.database.ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {

                for (DataSnapshot data : snapshot.getChildren()) {

                    User user = data.getValue(User.class);
                    if (user != null &&
                            user.getName() != null &&
                            user.getPassword() != null &&
                            user.getName().equals(username) &&
                            user.getPassword().equals(password)) {

                        callback.onResult(true, user.getName());
                        return;
                    }
                }
                callback.onResult(false, "Invalid username or password");
            }

            @Override
            public void onCancelled(com.google.firebase.database.DatabaseError error) {
                callback.onResult(false, error.getMessage());
            }
        });
    }

    // 🔹 Register User
    public void registerUser(User user, FirebaseCallback callback) {
        usersRef.push().setValue(user)
                .addOnSuccessListener(unused -> callback.onComplete(true))
                .addOnFailureListener(e -> callback.onComplete(false));
    }

    // 🔹 Register Worker
    public void registerWorker(Worker worker, FirebaseCallback callback) {
        workersRef.push().setValue(worker)
                .addOnSuccessListener(unused -> callback.onComplete(true))
                .addOnFailureListener(e -> callback.onComplete(false));
    }

    // 🔹 Callbacks
    public interface FirebaseCallback {
        void onComplete(boolean success);
    }

    public interface LoginCallback {
        void onResult(boolean success, String messageOrName);
    }
}
