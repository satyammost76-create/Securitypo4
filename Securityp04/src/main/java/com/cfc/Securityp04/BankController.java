package com.cfc.Securityp04;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BankController {
    @Autowired
    AccountService service;
    @GetMapping("/balance")
    public  String getBalance() {
        return service.getBalance();

    }
    @PostMapping("/close")
    public  String closeAccount() {
        return service.closeAccount();

    }
    @GetMapping("/about")
    public  String About() {
        return "helow sir lunch me hai";

    }
}
