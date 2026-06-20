package com.example.service.impl;

import com.example.dto.AccountsDto;
import com.example.dto.CoursesDto;
import com.example.dto.CustomerDetailsDto;
import com.example.dto.OlympicRoundsDto;
import com.example.entity.Accounts;
import com.example.entity.Customer;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.AccountsMapper;
import com.example.mapper.CustomerMapper;
import com.example.repository.AccountsRepository;
import com.example.repository.CustomerRepository;
import com.example.service.ICustomerService;
import com.example.service.client.CoursesFeignClient;
import com.example.service.client.OlympicRoundsFeignClient;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements ICustomerService {

    private CustomerRepository customerRepository;
    private AccountsRepository accountsRepository;
    private CoursesFeignClient coursesFeignClient;
    private OlympicRoundsFeignClient olympicRoundsFeignClient;

    /**
     *
     * @param mobileNumber входной номер телефона
     * @param correlationId Correlation ID значение, сгенерируемое шлюзом
     * @return Данные клиента основанные на мобильном телефоне
     */
    @Override
    public CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber));
        Accounts accounts = accountsRepository.findByCustomer_CustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString()));

        CustomerDetailsDto customerDetailsDto = CustomerMapper.mapToCustomerDetailsDto(customer, new CustomerDetailsDto());
        customerDetailsDto.setAccountsDto(AccountsMapper.mapToAccountDto(accounts, new AccountsDto()));

        ResponseEntity<CoursesDto> courseDto = coursesFeignClient.fetchCourseDetails(correlationId, mobileNumber);
        if(null != courseDto) {
            customerDetailsDto.setCoursesDto(courseDto.getBody());
        }

        ResponseEntity<OlympicRoundsDto> olympicRoundsDto = olympicRoundsFeignClient.fetchOlympicRoundDetails(correlationId, mobileNumber);
        if(null != olympicRoundsDto) {
            customerDetailsDto.setOlympicRoundsDto(olympicRoundsDto.getBody());
        }

        return customerDetailsDto;
    }
}
