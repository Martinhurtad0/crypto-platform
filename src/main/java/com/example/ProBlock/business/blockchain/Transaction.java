package com.example.ProBlock.business.blockchain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Transaction {

    private final String id;
    private final String sender;
    private final String receiver;
    private final BigDecimal amount;
    private final Instant timestamp;

    public Transaction(String sender, String receiver, BigDecimal amount) {
        this.id = UUID.randomUUID().toString();
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.timestamp = Instant.now();
    }

    public String getId() {
        return id;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
