package com.example.mapper;

import com.example.dto.AccountsDto;
import com.example.dto.CustomerDetailsDto;
import com.example.dto.CustomerDto;
import com.example.entity.Accounts;
import com.example.entity.Customer;

public class CustomerMapper {

    public static CustomerDto mapToCustomerDto(Customer customer, CustomerDto customerDto) {
        customerDto.setName(customer.getName());
        customerDto.setEmail(customer.getEmail());
        customerDto.setMobileNumber(customer.getMobileNumber());
        customerDto.setDateBirth(customer.getDateBirth());
        AccountsDto accountsDto = AccountsMapper.mapToAccountDto(customer.getAccounts(), new AccountsDto());
        customerDto.setAccountsDto(accountsDto);
        return customerDto;
    }

    public static Customer mapToCustomerWithoutAccount(CustomerDto customerDto, Customer customer) {
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setMobileNumber(customerDto.getMobileNumber());
        customer.setDateBirth(customerDto.getDateBirth());
        return customer;
    }

    public static Customer mapToCustomer(CustomerDto customerDto, Customer customer) {
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setMobileNumber(customerDto.getMobileNumber());
        customer.setDateBirth(customerDto.getDateBirth());
        Accounts accounts = AccountsMapper.mapToAccounts(customerDto.getAccountsDto(), new Accounts());
        customer.setAccounts(accounts);
        return customer;
    }

    public static CustomerDetailsDto mapToCustomerDetailsDto(Customer customer, CustomerDetailsDto customerDetailsDto) {
        customerDetailsDto.setName(customer.getName());
        customerDetailsDto.setEmail(customer.getName());
        customerDetailsDto.setMobileNumber(customer.getMobileNumber());
        return customerDetailsDto;
    }
}
