/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.qrcodegenerator;

/**
 *
 * @author chanulyasamaraweera
 */

import java.nio.charset.StandardCharsets;


public class QRCodeGenerator {

    public byte[] generateQRCodeImage(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL cannot be null or blank.");
        }
        // Replace with a QR library (such as ZXing) in full implementation
        return url.getBytes(StandardCharsets.UTF_8);
    }
}