package com.example.filiere_service.config;

import java.security.interfaces.RSAPublicKey;

public class RsaKeys {

    private final RSAPublicKey publicKey;

    public RsaKeys(RSAPublicKey publicKey) {
        this.publicKey = publicKey;
    }

    public RSAPublicKey publicKey() {
        return publicKey;
    }
}

