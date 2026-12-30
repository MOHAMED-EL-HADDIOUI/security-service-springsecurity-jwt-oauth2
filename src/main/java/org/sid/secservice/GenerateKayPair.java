package org.sid.secservice;

import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;

public class GenerateKayPair {
    public static void main(String[] args) throws NoSuchAlgorithmException, IOException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        KeyPair keyPair = keyPairGenerator.generateKeyPair();

        Path secretsDirectory = Path.of("secrets");
        Files.createDirectories(secretsDirectory);

        try (PemWriter publicWriter = new PemWriter(
                Files.newBufferedWriter(secretsDirectory.resolve("public.pem")))) {
            publicWriter.writeObject(new PemObject("PUBLIC KEY", keyPair.getPublic().getEncoded()));
        }

        try (PemWriter privateWriter = new PemWriter(
                Files.newBufferedWriter(secretsDirectory.resolve("private.pem")))) {
            privateWriter.writeObject(new PemObject("PRIVATE KEY", keyPair.getPrivate().getEncoded()));
        }
    }
}
