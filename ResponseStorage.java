/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.responsestorage;

/**
 *
 * @author samaraweera
 */

import java.nio.charset.StandardCharsets;// converts string to bytes
import java.util.Set;//no duplicate elements.
import java.util.concurrent.ConcurrentHashMap;//A thread-safe 


public class ResponseStorage { 

    private final Set<String> submittedTokenHashes = ConcurrentHashMap.newKeySet();// creates a threda safe set

    public void saveAnonymously(Object response) {// method
        if (response == null) {
            throw new IllegalArgumentException("Response cannot be null.");
        }
        // anonymous response data without linking to access code, user ID, IP, or exact timestamp
    }

    public boolean hasSubmitted(String tokenHash) { //method  //Checks if the token has previously been submitted
        if (tokenHash == null || tokenHash.isBlank()) {
            return false;
        }
    
        return submittedTokenHashes.contains(tokenHash);
    }

    public void recordSubmissionTokenHash(String tokenHash) {// method
        if (tokenHash != null && !tokenHash.isBlank()) {
            submittedTokenHashes.add(tokenHash);
        } 
        
    }
}