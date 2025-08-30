package com.week8.regis.week8Assignment;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bank")
public class BankController {
    private static final Logger logger = LogManager.getLogger(BankController.class);

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/createAccount")
    public ResponseEntity<String> creatAccount(@RequestBody Account account) {
        try {
            bankService.createAccount(account);
            logger.info("Account created successfully");
            Long customerId = account.getCustomer() != null ? account.getCustomer().getId() : null;
            return ResponseEntity.status(HttpStatus.CREATED).body("Account created successfully");
        } catch (Exception e) {
       logger.error("Failed to create account: {}",e.getMessage());
       return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create account");
        }
    }


    @PostMapping("/registerCustomer")
    public ResponseEntity<String> registerCustomer(@RequestBody Map<String, String> request) {
        try {
            String name = request.get("name");
            if(name == null || name.isEmpty()) {
                logger.warn("Customer name is empty");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Customer name is empty");
            }
            bankService.registerCustomer(name);

            logger.info("Customer registered successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body("Customer registered successfully");
        }catch (Exception e) {
            logger.error("Failed to register customer: {}",e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to register customer");
        }
    }


    @PostMapping("/customer/{customerId}/accounts")
    public ResponseEntity<String> addAccountToCustomer(@PathVariable Long customerId, @RequestBody Account newAccount) {

        bankService.addAccountToCustomer(customerId, newAccount);
        return ResponseEntity.status(HttpStatus.CREATED).body("Account added successfully to  customer");
    }


    @GetMapping("/accounts/{accountId}")
    public ResponseEntity<Account> getAccountById(@PathVariable Long accountId) {
        Account account = bankService.getAccountById(accountId);
        return ResponseEntity.ok(account);

    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = bankService.getAllCustomer();
        logger.info("Customer list retrieved successfully");
        return ResponseEntity.ok(customers);


    }
}
