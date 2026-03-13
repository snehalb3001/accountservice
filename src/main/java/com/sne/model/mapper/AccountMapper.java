package com.sne.model.mapper;

import org.springframework.beans.BeanUtils;

import com.sne.model.AccountStatus;
import com.sne.model.AccountType;
import com.sne.model.dto.AccountDto;
import com.sne.model.entity.Account;

import java.util.Objects;

public class AccountMapper extends BaseMapper<Account, AccountDto> {


//    @Override
//    public Account convertToEntity(AccountDto dto, Object... args) {
//        Account account = new Account();
//        if(!Objects.isNull(dto)){
//            BeanUtils.copyProperties(dto, account);
//        }
//        
//        return account;
//    }
//
//    @Override
//    public AccountDto convertToDto(Account entity, Object... args) {
//
//        AccountDto accountDto = new AccountDto();
//        if(!Objects.isNull(entity)) {
//            BeanUtils.copyProperties(entity, accountDto);
//        }
//        return accountDto;
//    }
	
	public Account convertToEntity(AccountDto dto, Object... args) {
	    if (Objects.isNull(dto)) {
	        return null;
	    }
	    Account account = new Account();
	    BeanUtils.copyProperties(dto, account);
	    
	    if (dto.getAccountType() != null) {
	        account.setAccountType(AccountType.valueOf(dto.getAccountType().toUpperCase()));
	    }

	    if (dto.getAccountStatus() != null) {
	        account.setAccountStatus(AccountStatus.valueOf(dto.getAccountStatus().toUpperCase()));
	    }
	    return account;
	}
	
	@Override
	public AccountDto convertToDto(Account entity, Object... args) {
	    if (Objects.isNull(entity)) {
	        return null;
	    }
	    AccountDto accountDto = new AccountDto();
	    BeanUtils.copyProperties(entity, accountDto);
	    
	    if (entity.getAccountType() != null) {
	        accountDto.setAccountType(entity.getAccountType().name());
	    }
	    if (entity.getAccountStatus() != null) {
	        accountDto.setAccountStatus(entity.getAccountStatus().name());
	    }
	    return accountDto;
	}
}
