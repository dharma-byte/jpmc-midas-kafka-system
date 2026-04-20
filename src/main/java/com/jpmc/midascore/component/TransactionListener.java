package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.foundation.Incentive;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class TransactionListener {

    private final DatabaseConduit databaseConduit;
    private final RestTemplate restTemplate;

    public TransactionListener(DatabaseConduit databaseConduit,
                               RestTemplate restTemplate) {
        this.databaseConduit = databaseConduit;
        this.restTemplate = restTemplate;
    }

    @KafkaListener(topics = "${general.kafka-topic}")
    public void listen(Transaction transaction) {

        Long senderId = transaction.getSenderId();
        Long recipientId = transaction.getRecipientId();
        Float amount = transaction.getAmount();

        var senderOpt = databaseConduit.findById(senderId);
        var recipientOpt = databaseConduit.findById(recipientId);

        if (senderOpt.isPresent() && recipientOpt.isPresent()) {

            UserRecord sender = senderOpt.get();
            UserRecord recipient = recipientOpt.get();

            if (sender.getBalance() >= amount) {

                //  CALL INCENTIVE API
                String url = "http://localhost:8080/incentive";
                Incentive incentive = restTemplate.postForObject(
                        url,
                        transaction,
                        Incentive.class
                );

                float incentiveAmount = (incentive != null) ? incentive.getAmount() : 0;

                // Update balances
                sender.setBalance(sender.getBalance() - amount);
                recipient.setBalance(recipient.getBalance() + amount + incentiveAmount);

                databaseConduit.save(sender);
                databaseConduit.save(recipient);

                // Save transaction with incentive
                TransactionRecord record =
                        new TransactionRecord(sender, recipient, amount);

                databaseConduit.saveTransaction(record);

                // DEBUG for Task 4
                if ("wilbur".equalsIgnoreCase(recipient.getName()) ||
                        "wilbur".equalsIgnoreCase(sender.getName())) {

                    System.out.println("WILBUR BALANCE: " +
                            (recipient.getName().equalsIgnoreCase("wilbur")
                                    ? recipient.getBalance()
                                    : sender.getBalance()));
                }
            }
        }
    }
}