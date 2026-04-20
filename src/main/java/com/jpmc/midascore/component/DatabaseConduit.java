package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.repository.UserRepository;
import com.jpmc.midascore.repository.TransactionRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DatabaseConduit {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public DatabaseConduit(UserRepository userRepository,
                           TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    // Save user
    public void save(UserRecord userRecord) {
        userRepository.save(userRecord);
    }

    // Save transaction
    public void saveTransaction(TransactionRecord transactionRecord) {
        transactionRepository.save(transactionRecord);
    }

    // Find user by ID
    public Optional<UserRecord> findById(Long id) {
        return userRepository.findById(id);
    }

    // Get all users
    public Iterable<UserRecord> findAll() {
        return userRepository.findAll();
    }
}