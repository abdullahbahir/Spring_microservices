package com.week8.regis.week8Assignment;

import java.util.List;

public interface BankService {
    void createAccount(Account account);
    void registerCustomer(String customerName);
    void addAccountToCustomer(Long customerId, Account newAccount);
    Account getAccountById(Long accountId);
    List<Customer> getAllCustomer();

}
