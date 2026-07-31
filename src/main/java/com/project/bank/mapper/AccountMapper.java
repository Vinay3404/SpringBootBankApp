package com.project.bank.mapper;

import com.project.bank.Model.Account;
import com.project.bank.dto.AccountDto;

public class AccountMapper {

    public static AccountDto mapToAccountDto(Account account){
        return AccountDto.builder().id(account.getId())
                .accountHolderName(account.getAccountHolderName())
                .balance(account.getBalance())
                .build();
    }

    public static Account mapToAccount(AccountDto accountDto) {
        return Account.builder().id(accountDto.getId())
                .accountHolderName(accountDto.getAccountHolderName())
                .balance(accountDto.getBalance())
                .build();
    }
}
