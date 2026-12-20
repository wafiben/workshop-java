package com.example.demo;

import com.example.demo.classes.Account;
import com.example.demo.classes.RestResponse;
import com.example.demo.classes.Transaction;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RestResponseTest extends Demo1ApplicationTests {
    private RestResponse response;

    private List<Transaction> transactions = new ArrayList<>();

    private Account account;

    @AfterEach
    void tearDown() {
        response = new RestResponse(null, null, null, null);
    }

    @Test
    void shouldHaveTheResponseOfTransactions() {
        Transaction transaction = new Transaction(
                "transaction-001",
                new BigDecimal("150.75"),
                "TND"
        );

        transactions.add(transaction);
        response = new RestResponse<List<Transaction>>(null, "200", "success", transactions);

        assert (response.getValue()).equals(transactions);
    }

    @Test
    void shouldHaveTheResponseOfJustOneAccount() {
        account = new Account("1", "JOE doe", "200");
        response = new RestResponse<Account>(null, "200", "success", account);
        assert (response.getValue()).equals(account);
    }

}
