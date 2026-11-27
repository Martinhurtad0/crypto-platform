package com.example.ProBlock.business.blockchain;



import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.List;

public class Block {

    private final int index;
    private final Instant timestamp;
    private final List<Transaction> transactions;
    private final String previousHash;
    private String hash;

    public Block(
            int index,
            List<Transaction> transactions,
            String previousHash
    ) {
        this.index = index;
        this.timestamp = Instant.now();
        this.transactions = List.copyOf(transactions);
        this.previousHash = previousHash;
        this.hash = calculateHash();
    }

    public String calculateHash() {
        String data = index
                + timestamp.toString()
                + previousHash
                + transactions.stream()
                .map(transaction ->
                        transaction.getId()
                                + transaction.getSender()
                                + transaction.getReceiver()
                                + transaction.getAmount().toPlainString()
                                + transaction.getTimestamp().toString()
                )
                .reduce("", String::concat);

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hashBytes = digest.digest(
                    data.getBytes(StandardCharsets.UTF_8)
            );

            StringBuilder hexString = new StringBuilder();

            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }

    public int getIndex() {
        return index;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public String getHash() {
        return hash;
    }
}
