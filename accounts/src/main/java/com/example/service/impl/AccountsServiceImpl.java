package com.example.service.impl;

import com.example.constants.AccountsConstants;
import com.example.dto.AccountsDto;
import com.example.dto.CustomerDto;
import com.example.entity.Accounts;
import com.example.entity.Customer;
import com.example.exception.CustomerAlreadyExistsException;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.AccountsMapper;
import com.example.mapper.CustomerMapper;
import com.example.repository.AccountsRepository;
import com.example.repository.CustomerRepository;
import com.example.service.IAccountsService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

    /**
     *
     * @param customerDto CustomerDto Object
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if (optionalCustomer.isPresent()) {
            throw new CustomerAlreadyExistsException("Клиент уже зарегистрирован по указанному номеру мобильного телефона " + customerDto.getMobileNumber());
        }
        Customer customer = CustomerMapper.mapToCustomerWithoutAccount(customerDto, new Customer());
        Customer savedCustomer = customerRepository.saveAndFlush(customer);
        Accounts accounts = accountsRepository.saveAndFlush(createNewAccount(savedCustomer));
        savedCustomer.setAccounts(accounts);
        customerRepository.save(savedCustomer);
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return данные аккаунта на основе входного номера телефона
     */
    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber));
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        return customerDto;
    }

    /**
     *
     * @param customerDto CustomerDto Object
     * @return boolean указывающее успешно ли прошло изменение данных аккаунта
     */
    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        Customer customer = customerRepository.findByMobileNumber(customerDto.getMobileNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", customerDto.getMobileNumber()));
        AccountsDto accountsDto = customerDto.getAccountsDto();
        if (accountsDto != null) {
            Accounts accounts = accountsRepository.findById(accountsDto.getAccountNumber())
                    .orElseThrow(() -> new ResourceNotFoundException("Account", "AccountNumber", accountsDto.getAccountNumber().toString()));
            AccountsMapper.mapToAccounts(accountsDto, accounts);
            accountsRepository.save(accounts);
            isUpdated = true;
        }
        return isUpdated;
    }

    /**
     *
     * @param mobileNumber входной номер телефона
     * @return boolean указывающее успешно ли прошло удаление данных аккаунта
     */
    @Override
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber));
        accountsRepository.deleteByCustomer_CustomerId(customer.getCustomerId());
        return true;
    }

    /**
     *
     * @param customer Customer Object
     * @return новые данные аккаунта
     */
    private Accounts createNewAccount(Customer customer) {
        Accounts newAccounts = new Accounts();
        newAccounts.setCustomer(customer);
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccounts.setAccountNumber(randomAccNumber);
        newAccounts.setAccountType(AccountsConstants.BUDGET);
        newAccounts.setBranchAddress(AccountsConstants.ADDRESS);
        return newAccounts;
    }
}
