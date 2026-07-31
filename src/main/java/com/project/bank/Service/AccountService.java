package com.project.bank.Service;

import com.project.bank.dto.AccountDto;

import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);

    AccountDto depositIntoAccount(Long id, double balance);

    AccountDto findById(Long id);

    AccountDto withdrawFromAccount(Long id, double balance);

    List<AccountDto> getAllAccount();

    void deleteById(Long id);
}
