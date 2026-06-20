package com.example.service;

import com.example.dto.CustomerDetailsDto;
import com.example.dto.CustomerDto;

public interface ICustomerService {

    /**
     *
     * @param mobileNumber входной номер телефона
     * @param correlationId Correlation ID значение, сгенерируемое шлюзом
     * @return Данные клиента основанные на мобильном телефоне
     */
    public CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId);
}
