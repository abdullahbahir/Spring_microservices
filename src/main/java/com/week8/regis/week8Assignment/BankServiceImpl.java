package com.week8.regis.week8Assignment;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@Transactional
public class BankServiceImpl implements BankService {


    private static final Logger logger = LogManager.getLogger(BankServiceImpl.class);

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;

    @Autowired
    public BankServiceImpl(CustomerRepository customerRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    @Async
    public CompletableFuture<Account> createAccountAsync(Account account) {
        accountRepository.save(account);
        return CompletableFuture.completedFuture(account);
    }

    @Override
    public void createAccount(Account account) {
        if(account.getCustomer() ==null){
            throw new IllegalArgumentException("Account must have a customer assigned");
        }
        accountRepository.save(account);
        logger.info("Account created with ID: " + account.getId(), account.getCustomer().getName());
    }

    @Override
    public void registerCustomer(String customerName) {
        Customer customer = new Customer();

        customer.setName(customerName);
        customerRepository.save(customer);
        logger.info("Customer registered successfully", customerName);
    }

    @Override
    public void addAccountToCustomer(Long customerId, Account newAccount) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer with id " + customerId + " not found"));
        newAccount.setCustomer(customer);
        accountRepository.save(newAccount);
        logger.info("Account added successfully to customer {}", customer.getName());

    }


    @Override
    public Account getAccountById(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account with id " + accountId + " not found"));

    }

    public List<Customer> getAllCustomer() {
        return customerRepository.findAll();
    }

}
