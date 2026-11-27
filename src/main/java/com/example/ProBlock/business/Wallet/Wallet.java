package com.example.ProBlock.business.Wallet;



import java.math.BigDecimal;
import java.util.UUID;

public class Wallet {

    private final String id;
    private final String owner;
    private BigDecimal balance;

    public Wallet(String owner) {

        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException(
                    "El propietario es obligatorio"
            );
        }

        this.id = UUID.randomUUID().toString();
        this.owner = owner;
        this.balance = BigDecimal.ZERO;
    }

    public String getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {

        validateAmount(amount);

        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {

        validateAmount(amount);

        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException(
                    "Fondos insuficientes"
            );
        }

        balance = balance.subtract(amount);
    }

    private void validateAmount(BigDecimal amount) {

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "El monto debe ser mayor que cero"
            );
        }
    }
}
