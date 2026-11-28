package com.example.ProBlock.business.blockchain;



import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Blockchain {

    private final List<Block> chain;
    private final List<Transaction> pendingTransactions;

    public Blockchain() {
        this.chain = new ArrayList<>();
        this.pendingTransactions = new ArrayList<>();

        createGenesisBlock();
    }

    //Crea el primer bloque
    private void createGenesisBlock() {
        Block genesisBlock = new Block(
                0,
                new ArrayList<>(),
                "0"
        );

        chain.add(genesisBlock);
    }

    //	Registra transacciones pendientes

    public void addTransaction(Transaction transaction) {

        if (transaction == null) {
            throw new IllegalArgumentException(
                    "La transacción no puede ser nula"
            );
        }

        if (transaction.getSender() == null
                || transaction.getReceiver() == null
                || transaction.getSender().isBlank()
                || transaction.getReceiver().isBlank()) {
            throw new IllegalArgumentException(
                    "Las wallets son obligatorias"
            );
        }

        if (transaction.getSender().equals(transaction.getReceiver())) {
            throw new IllegalArgumentException(
                    "No puedes transferir a la misma wallet"
            );
        }

        if (transaction.getAmount() == null
                || transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "El monto debe ser mayor que cero"
            );
        }

        pendingTransactions.add(transaction);
    }
    //Agrupa transacciones y crea un bloque
    public Block minePendingTransactions() {

        if (pendingTransactions.isEmpty()) {
            throw new IllegalStateException(
                    "No hay transacciones pendientes"
            );
        }

        Block previousBlock = getLatestBlock();

        Block newBlock = new Block(
                chain.size(),
                new ArrayList<>(pendingTransactions),
                previousBlock.getHash()
        );

        chain.add(newBlock);
        pendingTransactions.clear();

        return newBlock;
    }

    public Block getLatestBlock() {
        return chain.get(chain.size() - 1);
    }

    public List<Block> getChain() {
        return List.copyOf(chain);
    }

    public List<Transaction> getPendingTransactions() {
        return List.copyOf(pendingTransactions);
    }

    public boolean isChainValid() {

        for (int i = 1; i < chain.size(); i++) {

            Block currentBlock = chain.get(i);
            Block previousBlock = chain.get(i - 1);

            if (!currentBlock.getHash().equals(
                    currentBlock.calculateHash())) {
                return false;
            }

            if (!currentBlock.getPreviousHash().equals(
                    previousBlock.getHash())) {
                return false;
            }
        }

        return true;
    }
}
