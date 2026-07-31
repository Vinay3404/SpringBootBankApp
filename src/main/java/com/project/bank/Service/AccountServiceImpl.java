package com.project.bank.Service;

import com.project.bank.Model.Account;
import com.project.bank.Repository.AccountRepository;
import com.project.bank.dto.AccountDto;
import com.project.bank.mapper.AccountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account save = accountRepository.save(account);

        return AccountMapper.mapToAccountDto(save);
    }

    @Override
    public AccountDto depositIntoAccount(Long id, double balance) {
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Account doesn't exist ")
        );
//        if (account.getBalance() < balance) {
//            throw new RuntimeException("Insufficient balance..");
//        }
        double total = account.getBalance() + balance;
        account.setBalance(total);
        Account save = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(save);
    }

    @Override
    public AccountDto findById(Long id) {

        Account account = accountRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Sorry account doesn't exist")
        );

        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto withdrawFromAccount(Long id, double balance) {
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Account doesn't exist")
        );
        if (account.getBalance() < balance) {
            throw new RuntimeException("Insufficient Balance");
        }
        double v = account.getBalance() - balance;
        account.setBalance(v);
        accountRepository.save(account);

        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public List<AccountDto> getAllAccount() {
        List<Account> all = accountRepository.findAll();

       return all.stream()
                .map(account -> AccountMapper.mapToAccountDto(account)
                )
                .collect(Collectors.toList());

    }

    @Override
    public void deleteById(Long id) {
        accountRepository.deleteById(id);
    }


}
