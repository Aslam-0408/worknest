package com.example.workerapp;

import org.junit.Test;
import static org.junit.Assert.*;

public class ModelTest {

    @Test
    public void testUserCreation() {
        User user = new User("John Doe", "john@example.com", "password123", "1234567890", "123 Main St");
        
        assertEquals("John Doe", user.getName());
        assertEquals("john@example.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("1234567890", user.getMobile());
        assertEquals("123 Main St", user.getAddress());
    }

    @Test
    public void testUserSetters() {
        User user = new User();
        user.setName("Jane Doe");
        user.setEmail("jane@example.com");
        
        assertEquals("Jane Doe", user.getName());
        assertEquals("jane@example.com", user.getEmail());
    }

    @Test
    public void testWorkerCreation() {
        Worker worker = new Worker("Alice", "alice@example.com", "secret", "9876543210", 
                                    "25", "456 Side St", "BSc", "Plumbing", "5 years", "Plumber");
        
        assertEquals("Alice", worker.getName());
        assertEquals("Plumber", worker.getCategory());
        assertEquals("Plumbing", worker.getSkills());
        assertEquals("5 years", worker.getExperience());
    }

    @Test
    public void testWorkerSetters() {
        Worker worker = new Worker();
        worker.setCategory("Electrician");
        worker.setSkills("Wiring");
        
        assertEquals("Electrician", worker.getCategory());
        assertEquals("Wiring", worker.getSkills());
    }
}
