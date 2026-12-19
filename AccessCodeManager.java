package com.mycompany.accesscodemanager;

import java.util.ArrayList; // Ordered code list 
import java.util.HashSet;   // Check duplicates
import java.util.List;      // To store created codes
import java.util.Set;
import java.util.UUID;      // Creates unique valid codes 

class AccessCodeManager {
    
    // Encapsulation is used here, outside classes cannot directly access them 
    private List<String> codes = new ArrayList<>();     // To store the created valid codes
    private Set<String> usedCodes = new HashSet<>();    // To keep track of the codes that have been already used

    // How many codes to generate 
    public List<String> generateCodes(int count) {
        List<String> newCodes = new ArrayList<>();  // To store the codes generated during this call 

        for (int i = 0; i < count; i++) {
            String code = UUID.randomUUID().toString().substring(0, 6).toUpperCase();   // loop
            codes.add(code);
            newCodes.add(code);
        }

        return newCodes;
    }

    // Checks if code is valid and not used yet; marks it used if okay
    public boolean validateAndConsumeCode(String code) {
        if (code == null) {
            return false;
        }

        String cleanCode = code.trim();

        if (codes.contains(cleanCode) && !usedCodes.contains(cleanCode)) {
            usedCodes.add(cleanCode);
            return true;
        }

        return false;
    }

    // Encapsulation method, this is the only way used to safely updtate any data hidden 
    public List<String> getCodes() { 
        return codes;
    }
}