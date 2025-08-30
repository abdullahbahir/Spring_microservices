package com.week8.regis.week8Assignment;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;


@SpringBootTest
@Transactional
class UnitTest {
    private static final Logger logger = LogManager.getLogger(UnitTest.class);

    @Autowired
    BankService bankService;

    @Autowired
    BankServiceImpl bankServiceImpl;
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Test
    void testRegisterCustomer() {
        bankService.registerCustomer("Jani");
        List<Customer> customers = customerRepository.findAll();
        Assertions.assertEquals(1, customers.size());
        Assertions.assertEquals("Jani", customers.get(0).getName());
        logger.info("Customer registered" + customers);
    }


    @Test
    void testCreateAccount() {
        Customer customer = new Customer();
        customer.setName("Ali");
        customerRepository.save(customer);

        Account account = new Account();
        account.setType("Savings");
        account.setBalance(500);
        account.setCustomer(customer);

        bankService.createAccount(account);
        Account savedAccount = accountRepository.findById(account.getId()).orElse(null);
        Assertions.assertNotNull(savedAccount);
        Assertions.assertEquals("Savings", savedAccount.getType());
        Assertions.assertEquals(500, savedAccount.getBalance());
        Assertions.assertEquals(customer.getId(), savedAccount.getCustomer().getId());

    }

    @Test
    void testGetAccountById() {
        Customer customer = new Customer();
        customer.setName("Ali");
        customerRepository.save(customer);

        Account account = new Account();
        account.setType("Savings");
        account.setBalance(2000);
        account.setCustomer(customer);
        accountRepository.save(account);

        Account found = bankService.getAccountById(account.getId());
        Assertions.assertNotNull(found);
        Assertions.assertEquals("Savings", found.getType());
        Assertions.assertEquals(2000, found.getBalance());
    }

    @Test
    void testGetAllCustomers() {

        Customer customer = new Customer();
        customer.setName("Ali");
        Customer customer2 = new Customer();
        customer.setName("Khan");

        customerRepository.save(customer);
        customerRepository.save(customer2);

        List<Customer> allCustomers = bankService.getAllCustomer();
        Assertions.assertEquals(2,allCustomers.size());
    }


    @Test
    void testCreateAccountAsync() throws ExecutionException, InterruptedException {
        Customer customer = new Customer();
        customer.setName("Ali");
        customerRepository.save(customer);

        Account account = new Account();
        account.setType("Savings");
        account.setBalance(500);
        account.setCustomer(customer);
        CompletableFuture<Account> accountFuture = bankServiceImpl.createAccountAsync(account);
        Account savedAccount = accountFuture.get();
        Assertions.assertNotNull(savedAccount);
        Assertions.assertEquals("Savings", savedAccount.getType());
    }
}
