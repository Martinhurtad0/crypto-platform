package com.example.ProBlock.business;

import com.example.ProBlock.business.Wallet.Wallet;
import com.example.ProBlock.business.blockchain.Block;
import com.example.ProBlock.business.blockchain.Blockchain;
import com.example.ProBlock.business.blockchain.Transaction;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
class ProBlockBusinessApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void shouldCreateWalletsAndProcessTransaction() {

        // 1. Crear wallets
        Wallet alice = new Wallet("Alice");
        Wallet bob = new Wallet("Bob");

        // 2. Simular depósito inicial
        alice.deposit(new BigDecimal("10.00"));

        // 3. Crear blockchain
        Blockchain blockchain = new Blockchain();

        // 4. Crear transacción
        Transaction transaction = new Transaction(
                alice.getId(),
                bob.getId(),
                new BigDecimal("2.00")
        );

        // 5. Registrar transacción
        blockchain.addTransaction(transaction);

        // 6. Crear bloque
        Block block = blockchain.minePendingTransactions();

        // 7. Validaciones
        assertEquals(1, block.getIndex());
        assertEquals(1, block.getTransactions().size());
        assertTrue(blockchain.isChainValid());

        assertEquals(
                new BigDecimal("10.00"),
                alice.getBalance()
        );
    }
}
