package com.project.bank.Contoller;


import com.project.bank.Service.AccountServiceImpl;
import com.project.bank.dto.AccountDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    AccountServiceImpl accountService;

    public AccountController(AccountServiceImpl accountService){
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    @PutMapping("/deposit/{id}")
    public ResponseEntity<AccountDto> depositIntoAccount(@PathVariable Long id,
                                                         @RequestBody Map<String, Double> request) {
        AccountDto accountDto = accountService.depositIntoAccount(id, request.get("balance"));
        return ResponseEntity.ok(accountDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> findById(@PathVariable Long id) {
        AccountDto byId = accountService.findById(id);
        return ResponseEntity.ok(byId);
    }

    @PutMapping("/withdraw/{id}")
    public ResponseEntity<AccountDto> withdrawl(@PathVariable Long id,@RequestBody Map<String, Double> request) {
        Double balance = request.get("balance");
        AccountDto accountDto = accountService.withdrawFromAccount(id, balance);
        return ResponseEntity.ok(accountDto);
    }

    @GetMapping("/all")
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccount());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
         accountService.deleteById(id);
         return ResponseEntity.ok("Account has been deleted");
    }
}
